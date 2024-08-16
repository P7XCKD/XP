using System;
using System.Drawing;
using System.IO;
using System.Windows.Forms;
using AxWMPLib;

namespace Probz_Blackjack
{
    public partial class Form4 : Form
    {
        private Rectangle hitArea;
        private Rectangle standArea;
        private Rectangle roundNumberArea;
        private Rectangle totalCardValueArea;
        private Rectangle userHandArea;
        private Rectangle dealerUpcardArea;
        private Rectangle quitArea;

        public Form4()
        {
            InitializeComponent();
            this.Resize += Form4_Resize; // Subscribe to the resize event
            this.KeyDown += Form4_KeyDown; // Subscribe to the KeyDown event
            this.KeyPreview = true; // Ensure the form captures key events
        }

        private void Form4_Resize(object sender, EventArgs e)
        {
            // Adjust overlay or other elements as needed when the form is resized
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

                // Define clickable areas and set PictureBox size
                Timer timer = new Timer();
                timer.Interval = 1000; // 1 second delay
                timer.Tick += Timer_Tick;
                timer.Start();
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void Timer_Tick(object sender, EventArgs e)
        {
            Timer timer = sender as Timer;
            if (timer != null)
            {
                timer.Stop(); // Stop the timer as we no longer need it
                timer.Tick -= Timer_Tick; // Unsubscribe from the Tick event

                // Define clickable areas
                hitArea = new Rectangle(new Point(580, 600), new Size(868 - 580, 737 - 600));
                standArea = new Rectangle(new Point(1001, 597), new Size(1311 - 1001, 736 - 597));
                roundNumberArea = new Rectangle(new Point(1222, 50), new Size(1274 - 1222, 116 - 50));
                totalCardValueArea = new Rectangle(new Point(986, 171), new Size(1033 - 986, 216 - 171));
                userHandArea = new Rectangle(new Point(605, 248), new Size(1264 - 605, 569 - 248));
                dealerUpcardArea = new Rectangle(new Point(101, 422), new Size(531 - 101, 600 - 422));
                quitArea = new Rectangle(new Point(647, 144), new Size(910 - 647, 227 - 144));

                // Set pictureBox1 to cover userHandArea
                pictureBox1.Size = userHandArea.Size;
                pictureBox1.Location = userHandArea.Location;

                // Hook up the click event
                axWindowsMediaPlayer1.ClickEvent += axWindowsMediaPlayer1_ClickEvent;

                // Start displaying cards
                DisplayCards();
            }
        }

        private void DisplayCards()
        {
            string[] suits = { "H", "D", "C", "S" }; // Hearts, Diamonds, Clubs, Spades
            string[] ranks = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A" };

            int totalCards = suits.Length * ranks.Length;
            int delay = 1000; // 1 second delay between cards
            int cardsShown = 0; // Counter for the number of cards shown

            Timer cardTimer = new Timer();
            cardTimer.Interval = delay;
            cardTimer.Tick += (sender, e) =>
            {
                Timer timer = sender as Timer;
                int cardIndex = (int)timer.Tag;

                if (cardIndex < totalCards)
                {
                    string suit = suits[cardIndex / ranks.Length];
                    string rank = ranks[cardIndex % ranks.Length];
                    string cardName = $"{rank}{suit}";
                    string imagePath = Path.Combine(Application.StartupPath, "inventory", "images", $"{cardName}.jpg");

                    if (File.Exists(imagePath))
                    {
                        pictureBox1.Image = Image.FromFile(imagePath);
                    }
                    else
                    {
                        pictureBox1.Image = null; // Handle missing image case
                    }

                    timer.Tag = cardIndex + 1; // Update card index
                    cardsShown++; // Increment card count
                }
                else
                {
                    timer.Stop(); // Stop the timer when all cards are displayed
                    pictureBox1.Image = null; // Clear the PictureBox after displaying all cards
                    MessageBox.Show($"All cards shown. Total cards displayed: {cardsShown}", "Card Display Complete", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
            };
            cardTimer.Tag = 0; // Initialize card index
            cardTimer.Start();
        }

        private void axWindowsMediaPlayer1_ClickEvent(object sender, _WMPOCXEvents_ClickEvent e)
        {
            Point clickPoint = new Point(e.fX, e.fY);

            // Check if the click is within any defined rectangles
            if (hitArea.Contains(clickPoint))
            {
                MessageBox.Show("Hit area clicked");
            }
            else if (standArea.Contains(clickPoint))
            {
                MessageBox.Show("Stand area clicked");
            }
            else if (roundNumberArea.Contains(clickPoint))
            {
                MessageBox.Show("Round Number area clicked");
            }
            else if (totalCardValueArea.Contains(clickPoint))
            {
                MessageBox.Show("Total Card Value area clicked");
            }
            else if (userHandArea.Contains(clickPoint))
            {
                MessageBox.Show("User Hand area clicked");
            }
            else if (dealerUpcardArea.Contains(clickPoint))
            {
                MessageBox.Show("Dealer Upcard area clicked");
            }
            else if (quitArea.Contains(clickPoint))
            {
                MessageBox.Show("Quit area clicked");
                Application.Exit(); // Close the application
            }
        }

        private void Form4_KeyDown(object sender, KeyEventArgs e)
        {
            if (e.KeyCode == Keys.Escape)
            {
                MessageBox.Show("ESC pressed");
                Application.Exit(); // Close the application
            }
        }
    }
}
