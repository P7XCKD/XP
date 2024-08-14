using System;
using System.Collections.Generic;
using System.Drawing;
using System.IO;
using System.Windows.Forms;
using AxWMPLib;
using blackjack_by_PR7BZ;
using blackjax; // include this for blackjack logic

namespace Probz_Blackjack
{
    public partial class Form4 : Form
    {
        private blackjack game;
        private List<string> playerHand;
        private List<string> dealerHand;
        private Rectangle hitArea;
        private Rectangle standArea;
        private int roundCount;
        private Timer timer; // Timer control

        public Form4()
        {
            InitializeComponent();
            this.Resize += Form4_Resize; // subscribe to the resize event
            this.Load += Form4_Load; // subscribe to the Load event

            // Initialize game logic
            game = new blackjack();
            playerHand = new List<string>();
            dealerHand = new List<string>();
            roundCount = 0; // Initialize round count

            // Define clickable areas for blackjack actions
            hitArea = new Rectangle(new Point(580, 600), new Size(868 - 580, 737 - 600));
            standArea = new Rectangle(new Point(1001, 597), new Size(1311 - 1001, 736 - 597));

            // Configure labels
            ConfigureLabels();

            // Initialize and configure timer
            timer = new Timer();
            timer.Interval = 1000; // 1 second delay
            timer.Tick += Timer_Tick;
        }

        private void Form4_Load(object sender, EventArgs e)
        {
            try
            {
                // Set up the media player with the relative and absolute paths
                string oldMediaFilePath = Path.Combine(Application.StartupPath, "inventory", "gameplay.mp4");
                string newMediaFilePath = @"E:\A5EV5C\blackjax\blackjax\bin\Debug\inventory\gameplay.mp4";

                string mediaFilePath = File.Exists(oldMediaFilePath) ? oldMediaFilePath : newMediaFilePath;

                if (File.Exists(mediaFilePath))
                {
                    axWindowsMediaPlayer1.URL = mediaFilePath;
                    axWindowsMediaPlayer1.settings.setMode("loop", true);
                    axWindowsMediaPlayer1.uiMode = "none"; // hide video ui
                    axWindowsMediaPlayer1.stretchToFit = true; // stretch video to fit the form
                }
                else
                {
                    MessageBox.Show("Media file not found: " + mediaFilePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }

                // Start the timer to apply full screen settings after a delay
                timer.Start();
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void Timer_Tick(object sender, EventArgs e)
        {
            // Stop the timer and apply full screen settings
            timer.Stop();
            this.FormBorderStyle = FormBorderStyle.None; // remove form border
            this.WindowState = FormWindowState.Maximized; // maximize the form

            // Start a new game
            StartNewGame();
        }

        private void StartNewGame()
        {
            // Increment round count
            roundCount++;

            // Reset and shuffle deck
            game.reset_deck();

            // Deal initial hands
            playerHand.Clear();
            dealerHand.Clear();
            playerHand.Add(game.generate_card());
            playerHand.Add(game.generate_card());
            dealerHand.Add(game.generate_card());
            dealerHand.Add(game.generate_card());

            // Update UI or perform actions as needed
            UpdateLabels();
        }

        private void Form4_Resize(object sender, EventArgs e)
        {
            // Adjust the layout of controls if needed
            UpdateLabels();
        }

        private void axWindowsMediaPlayer1_ClickEvent(object sender, _WMPOCXEvents_ClickEvent e)
        {
            Point clickPoint = new Point(e.fX, e.fY);

            if (hitArea.Contains(clickPoint))
            {
                Hit();
            }
            else if (standArea.Contains(clickPoint))
            {
                Stand();
            }
        }

        private void Hit()
        {
            playerHand.Add(game.generate_card());
            // Update UI to show new card
            // Check for bust or update game status
            int playerTotal = game.calculate_total(playerHand);
            if (playerTotal > 21)
            {
                MessageBox.Show("Player busts! Dealer wins.");
                // Optionally, start a new game or close the form
            }
            UpdateLabels();
        }

        private void Stand()
        {
            // Handle dealer's turn
            while (game.calculate_total(dealerHand) < 17)
            {
                dealerHand.Add(game.generate_card());
            }

            // Determine the winner and update UI
            int playerTotal = game.calculate_total(playerHand);
            int dealerTotal = game.calculate_total(dealerHand);

            if (playerTotal > 21)
            {
                MessageBox.Show("Player busts! Dealer wins.");
            }
            else if (dealerTotal > 21 || playerTotal > dealerTotal)
            {
                MessageBox.Show("Player wins!");
            }
            else if (playerTotal < dealerTotal)
            {
                MessageBox.Show("Dealer wins!");
            }
            else
            {
                MessageBox.Show("It's a tie!");
            }

            // Optionally, start a new game or close the form
            UpdateLabels();
        }

        private void UpdateLabels()
        {
            // Update labels with current game state
            label1.Text = $"Rounds: {roundCount}";
            label2.Text = $"Total: {game.calculate_total(playerHand)}";
            label3.Text = dealerHand.Count > 0 ? dealerHand[0] : "Dealer's Upcard";
            label4.Text = string.Join(", ", playerHand); // Show user cards
        }

        private void ConfigureLabels()
        {
            // Configure label1
            label1.Location = new Point(1218, 41);
            label1.Size = new Size(77, 80);
            label1.BackColor = Color.White;
            label1.Font = new Font("Arial", 20, FontStyle.Bold); // Set font size and style

            // Configure label2
            label2.Location = new Point(991, 163);
            label2.Size = new Size(121, 53);
            label2.BackColor = Color.White;
            label2.Font = new Font("Arial", 20, FontStyle.Bold); // Set font size and style

            // Configure label3
            label3.Location = new Point(105, 405);
            label3.Size = new Size(424, 210);
            label3.BackColor = Color.White;
            label3.Font = new Font("Arial", 20, FontStyle.Bold); // Set font size and style

            // Configure label4
            label4.Location = new Point(604, 245);
            label4.Size = new Size(672, 365);
            label4.BackColor = Color.White;
            label4.Font = new Font("Arial", 20, FontStyle.Bold); // Set font size and style
        }
    }
}
