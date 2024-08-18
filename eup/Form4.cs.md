using System;
using System.Drawing;
using System.IO;
using System.Windows.Forms;
using AxWMPLib;
using blackjax;

namespace Probz_Blackjack
{
    public partial class Form4 : Form
    {
        private Rectangle hitArea;
        private Rectangle standArea;
        private Rectangle quitArea;
        private int roundNumber = 1; // Initialize round number
        private blackjack game;
        private Timer loadTimer; // Timer for delayed operations

        public Form4()
        {
            InitializeComponent();
            // Initialize and start the timer
            loadTimer = new Timer();
            loadTimer.Interval = 1000; // Delay of 1000 milliseconds (1 second)
            loadTimer.Tick += LoadTimer_Tick;
            this.KeyDown += Form4_KeyDown; // Subscribe to the KeyDown event
            this.KeyPreview = true; // Ensure the form captures key events
            game = new blackjack();
        }

        private void Form4_Load(object sender, EventArgs e)
        {
            // Set form properties
            this.FormBorderStyle = FormBorderStyle.None; // Remove form border
            this.WindowState = FormWindowState.Maximized; // Maximize the form

            // Initialize the PictureBox size and location
            pictureBox1.Size = new Size(103, 203); // Set PictureBox size
            pictureBox1.Location = new Point(95, 413); // Set PictureBox location

            // Start the timer to delay further actions
            loadTimer.Start();
        }

        private void LoadTimer_Tick(object sender, EventArgs e)
        {
            loadTimer.Stop(); // Stop the timer after the first tick
            PerformPostLoadActions();
        }

        private void PerformPostLoadActions()
        {
            try
            {
                // Set up the media player with the relative path
                string mediaFilePath = Path.Combine(Application.StartupPath, "inventory", "gameplay.mp4");
                if (File.Exists(mediaFilePath))
                {
                    axWindowsMediaPlayer1.URL = mediaFilePath;
                    axWindowsMediaPlayer1.settings.setMode("loop", true);
                    axWindowsMediaPlayer1.uiMode = "none"; // Hide video UI
                    axWindowsMediaPlayer1.stretchToFit = true; // Stretch video to fit the form
                }
                else
                {
                    MessageBox.Show("Media file not found: " + mediaFilePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }

                // Define clickable areas
                DefineClickableAreas();

                // Update the round number label
                UpdateRoundNumber(roundNumber);

                // Set label1 properties with increased size
                SetLabelProperties(label1, 1222, 1274, 50, 116, "#262624", 40, FontStyle.Bold);

                // Shift label2 further to the right and set properties
                SetLabelProperties(label2, 1075, 1122, 171, 216, "#382c5c", 36, FontStyle.Bold);

                // Start a new game round
                StartNewGameRound();

                // Load the dealer's upcard image into the PictureBox
                LoadDealerUpcardImage();
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void DefineClickableAreas()
        {
            // Define clickable areas with provided coordinates
            hitArea = new Rectangle(new Point(580, 600), new Size(288, 137));
            standArea = new Rectangle(new Point(1001, 597), new Size(310, 139));
            quitArea = new Rectangle(new Point(576, 33), new Size(307, 119));

            // Hook up the click event
            axWindowsMediaPlayer1.ClickEvent += axWindowsMediaPlayer1_ClickEvent;
        }

        private void axWindowsMediaPlayer1_ClickEvent(object sender, _WMPOCXEvents_ClickEvent e)
        {
            Point clickPoint = new Point(e.fX, e.fY);

            // Check if the click is within any defined rectangles
            if (hitArea.Contains(clickPoint))
            {
                game.PlayerHit();
                UpdateGameUI();
            }
            else if (standArea.Contains(clickPoint))
            {
                game.PlayerStand();
                UpdateGameUI();
            }
            else if (quitArea.Contains(clickPoint))
            {
                Application.Exit(); // Close the application
            }
        }

        private void Form4_KeyDown(object sender, KeyEventArgs e)
        {
            if (e.KeyCode == Keys.Escape)
            {
                Application.Exit(); // Close the application
            }
        }

        // Method to update the round number display
        public void UpdateRoundNumber(int round)
        {
            roundNumber = round;
            label1.Text = roundNumber.ToString();
        }

        // Overloaded method to handle cases with no arguments
        public void UpdateRoundNumber()
        {
            UpdateRoundNumber(roundNumber);
        }

        // Start a new game round and update the UI
        private void StartNewGameRound()
        {
            game.StartNewRound();
            UpdateGameUI();
        }

        // Update the game UI based on the current game state
        private void UpdateGameUI()
        {
            var gameState = game.GetGameState();
            label2.Text = gameState.playerTotal.ToString();
        }

        // Helper method to set label properties
        private void SetLabelProperties(Label label, int startX, int endX, int startY, int endY, Color bgColor, int fontSize, FontStyle fontStyle)
        {
            label.BackColor = bgColor; // Set background color
            label.ForeColor = Color.White; // Set text color
            label.Font = new Font(label.Font.FontFamily, fontSize, fontStyle); // Set font size and style

            // Calculate center position
            int centerX = (startX + endX) / 2;
            int centerY = (startY + endY) / 2;

            // Set label position and size
            label.Location = new Point(centerX - (label.Width / 2), centerY - (label.Height / 2)); // Center the label
            label.Size = new Size(endX - startX, endY - startY); // Set the size based on provided dimensions
        }

        // Overloaded method to handle cases with hex color code
        private void SetLabelProperties(Label label, int startX, int endX, int startY, int endY, string bgColorHex, int fontSize, FontStyle fontStyle)
        {
            Color bgColor = ColorTranslator.FromHtml(bgColorHex); // Convert hex to Color
            SetLabelProperties(label, startX, endX, startY, endY, bgColor, fontSize, fontStyle);
        }

        // Method to load the dealer's upcard image into the PictureBox
        private void LoadDealerUpcardImage()
        {
            try
            {
                // Get the dealer's upcard (first card in the dealer's hand)
                var gameState = game.GetGameState();
                string dealerUpcard = gameState.dealerCards.Count > 0 ? gameState.dealerCards[0] : "hidden"; // Default to "hidden" if no cards are present

                // Define the path to the dealer's card image
                string cardImagePath = Path.Combine(Application.StartupPath, "inventory", "images", dealerUpcard + ".jpg");

                // Load the card image into the PictureBox
                if (File.Exists(cardImagePath))
                {
                    pictureBox1.Image = Image.FromFile(cardImagePath);
                }
                else
                {
                    pictureBox1.Image = Image.FromFile(Path.Combine(Application.StartupPath, "inventory", "images", "labelbg.png")); // Default image
                    MessageBox.Show("Card image not found: " + cardImagePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }

                // Set the PictureBox size mode to ensure the image fits properly
                pictureBox1.SizeMode = PictureBoxSizeMode.StretchImage;
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred while loading the card image: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}
