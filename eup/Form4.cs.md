using System;
using System.Collections.Generic;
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
        private int roundNumber = 1;
        private blackjack game;
        private Timer loadTimer;
        private List<PictureBox> dealerPictureBoxes; // List to manage dealer PictureBoxes

        public Form4()
        {
            InitializeComponent();

            // Initialize and start the timer
            loadTimer = new Timer
            {
                Interval = 1000 // Delay of 1000 milliseconds (1 second)
            };
            loadTimer.Tick += LoadTimer_Tick;
            this.KeyDown += Form4_KeyDown; // Subscribe to the KeyDown event
            this.KeyPreview = true; // Ensure the form captures key events
            game = new blackjack();

            // Initialize dealer PictureBoxes
            dealerPictureBoxes = new List<PictureBox>
            {
                pictureBox2, // Dealer card 1
                pictureBox3, // Dealer card 2
                pictureBox4, // Dealer card 3
                pictureBox5, // Dealer card 4
                pictureBox6, // Dealer card 5
                pictureBox7  // Dealer card 6
            };
        }

        private void Form4_Load(object sender, EventArgs e)
        {
            this.FormBorderStyle = FormBorderStyle.None;
            this.WindowState = FormWindowState.Maximized;

            // Initialize the PictureBox size and location
            pictureBox1.Size = new Size(103, 203); // Player card PictureBox
            pictureBox1.Location = new Point(95, 413);

            // Set sizes and locations for dealer PictureBoxes
            SetPictureBoxProperties(pictureBox1, new Point(95, 413)); // Reference position for player cards
            for (int i = 0; i < dealerPictureBoxes.Count; i++)
            {
                SetPictureBoxProperties(dealerPictureBoxes[i], new Point(95 + i * 120, 413)); // Adjust positions
            }

            // Start the timer to delay further actions
            loadTimer.Start();
        }

        private void LoadTimer_Tick(object sender, EventArgs e)
        {
            loadTimer.Stop();
            PerformPostLoadActions();
        }

        private void PerformPostLoadActions()
        {
            try
            {
                // Set up the media player
                string mediaFilePath = Path.Combine(Application.StartupPath, "inventory", "gameplay.mp4");
                if (File.Exists(mediaFilePath))
                {
                    axWindowsMediaPlayer1.URL = mediaFilePath;
                    axWindowsMediaPlayer1.settings.setMode("loop", true);
                    axWindowsMediaPlayer1.uiMode = "none";
                    axWindowsMediaPlayer1.stretchToFit = true;
                }
                else
                {
                    MessageBox.Show("Media file not found: " + mediaFilePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }

                DefineClickableAreas();
                UpdateRoundNumber(roundNumber);

                SetLabelProperties(label1, 1222, 1274, 50, 116, "#262624", 40, FontStyle.Bold);
                SetLabelProperties(label2, 1075, 1122, 171, 216, "#382c5c", 36, FontStyle.Bold);

                StartNewGameRound();
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void DefineClickableAreas()
        {
            hitArea = new Rectangle(new Point(580, 600), new Size(288, 137));
            standArea = new Rectangle(new Point(1001, 597), new Size(310, 139));
            quitArea = new Rectangle(new Point(576, 33), new Size(307, 119));

            axWindowsMediaPlayer1.ClickEvent += axWindowsMediaPlayer1_ClickEvent;
        }

        private void axWindowsMediaPlayer1_ClickEvent(object sender, _WMPOCXEvents_ClickEvent e)
        {
            Point clickPoint = new Point(e.fX, e.fY);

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
                Application.Exit();
            }
        }

        private void Form4_KeyDown(object sender, KeyEventArgs e)
        {
            if (e.KeyCode == Keys.Escape)
            {
                Application.Exit();
            }
        }

        public void UpdateRoundNumber(int round)
        {
            roundNumber = round;
            label1.Text = roundNumber.ToString();
        }

        public void UpdateRoundNumber()
        {
            UpdateRoundNumber(roundNumber);
        }

        private void StartNewGameRound()
        {
            game.StartNewRound();
            UpdateGameUI();
            LoadDealerCards(); // Load dealer cards based on the initial state
        }

        private void UpdateGameUI()
        {
            var gameState = game.GetGameState();
            label2.Text = gameState.playerTotal.ToString();
            LoadDealerCards(true); // Update dealer cards in the UI
        }

        private void SetLabelProperties(Label label, int startX, int endX, int startY, int endY, Color bgColor, int fontSize, FontStyle fontStyle)
        {
            label.BackColor = bgColor;
            label.ForeColor = Color.White;
            label.Font = new Font(label.Font.FontFamily, fontSize, fontStyle);

            int centerX = (startX + endX) / 2;
            int centerY = (startY + endY) / 2;

            label.Location = new Point(centerX - (label.Width / 2), centerY - (label.Height / 2));
            label.Size = new Size(endX - startX, endY - startY);
        }

        private void SetLabelProperties(Label label, int startX, int endX, int startY, int endY, string bgColorHex, int fontSize, FontStyle fontStyle)
        {
            Color bgColor = ColorTranslator.FromHtml(bgColorHex);
            SetLabelProperties(label, startX, endX, startY, endY, bgColor, fontSize, fontStyle);
        }

        private void LoadCardImage(string cardCode)
        {
            try
            {
                string cardImagePath = Path.Combine(Application.StartupPath, "inventory", "images", cardCode + ".jpg");

                if (File.Exists(cardImagePath))
                {
                    pictureBox1.Image = Image.FromFile(cardImagePath);
                }
                else
                {
                    pictureBox1.Image = Image.FromFile(Path.Combine(Application.StartupPath, "inventory", "images", "labelbg.png"));
                    MessageBox.Show("Card image not found: " + cardImagePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }

                pictureBox1.SizeMode = PictureBoxSizeMode.StretchImage;
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred while loading the card image: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        // Method to load dealer cards with first card revealed and others hidden
        private void LoadDealerCards(bool revealAll = false)
        {
            var dealerCards = game.GetDealerCards(); // Get dealer cards from the game

            for (int i = 0; i < dealerPictureBoxes.Count; i++)
            {
                if (i < dealerCards.Count)
                {
                    // Load the dealer's upcard in the first PictureBox and hide others
                    if (i == 0)
                    {
                        LoadDealerCardImage(0, dealerCards[0]); // Reveal the first dealer card
                    }
                    else
                    {
                        // Load hidden image for remaining cards
                        dealerPictureBoxes[i].Image = Image.FromFile(Path.Combine(Application.StartupPath, "inventory", "images", "hidden.jpg"));
                    }
                }
                else if (revealAll)
                {
                    // Hide PictureBox if no card for that index and reveal if necessary
                    dealerPictureBoxes[i].Image = null;
                }
            }
        }

        // Helper method to load a card image into a specific dealer PictureBox
        private void LoadDealerCardImage(int index, string cardCode)
        {
            try
            {
                string cardImagePath = Path.Combine(Application.StartupPath, "inventory", "images", cardCode + ".jpg");

                if (File.Exists(cardImagePath))
                {
                    dealerPictureBoxes[index].Image = Image.FromFile(cardImagePath);
                }
                else
                {
                    dealerPictureBoxes[index].Image = Image.FromFile(Path.Combine(Application.StartupPath, "inventory", "images", "labelbg.png"));
                    MessageBox.Show("Dealer card image not found: " + cardImagePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }

                dealerPictureBoxes[index].SizeMode = PictureBoxSizeMode.StretchImage;
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred while loading the dealer card image: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        // Helper method to set PictureBox properties
        private void SetPictureBoxProperties(PictureBox pictureBox, Point location)
        {
            pictureBox.Size = pictureBox1.Size;
            pictureBox.Location = location;
            pictureBox.SizeMode = PictureBoxSizeMode.StretchImage;
        }
    }
}

