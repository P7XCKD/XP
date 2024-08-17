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

        public Form4()
        {
            InitializeComponent();
            this.Resize += Form4_Resize; // Subscribe to the resize event
            this.KeyDown += Form4_KeyDown; // Subscribe to the KeyDown event
            this.KeyPreview = true; // Ensure the form captures key events
            game = new blackjack();
        }

        private void Form4_Resize(object sender, EventArgs e)
        {
            // Adjust clickable areas if needed when the form is resized
        }

        private void Form4_Load(object sender, EventArgs e)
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

                // Set form properties
                this.FormBorderStyle = FormBorderStyle.None; // Remove form border
                this.WindowState = FormWindowState.Maximized; // Maximize the form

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
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void DefineClickableAreas()
        {
            // Define clickable areas with provided coordinates
            hitArea = new Rectangle(new Point(603, 624), new Size(215, 114));
            standArea = new Rectangle(new Point(1012, 612), new Size(299, 124));
            quitArea = new Rectangle(new Point(573, 28), new Size(333, 117));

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
    }
}
