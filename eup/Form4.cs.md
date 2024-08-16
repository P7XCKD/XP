using System;
using System.Drawing;
using System.IO;
using System.Reflection.Emit;
using System.Windows.Forms;
using AxWMPLib;

namespace Probz_Blackjack
{
    public partial class Form4 : Form
    {
        private Rectangle hitArea;
        private Rectangle standArea;
        private Rectangle quitArea;
        private int roundNumber = 1; // Initialize round number

        public Form4()
        {
            InitializeComponent();
            this.Resize += Form4_Resize; // Subscribe to the resize event
            this.KeyDown += Form4_KeyDown; // Subscribe to the KeyDown event
            this.KeyPreview = true; // Ensure the form captures key events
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

                // Set label1 properties
                label1.BackColor = ColorTranslator.FromHtml("#262624"); // Set background color
                label1.ForeColor = Color.White; // Set text color
                label1.Font = new Font(label1.Font.FontFamily, 36, FontStyle.Bold); // Set font size and style

                // Calculate center position
                int centerX = (1222 + 1274) / 2;
                int centerY = (50 + 116) / 2;

                // Set label1 position and size
                label1.Location = new Point(centerX - (label1.Width / 2), centerY - (label1.Height / 2)); // Center the label
                label1.Size = new Size(52, 66); // Set the size based on provided dimensions
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }


        private void DefineClickableAreas()
        {
            // Define clickable areas with sample coordinates
            hitArea = new Rectangle(new Point(580, 600), new Size(288, 137)); // Example coordinates and size
            standArea = new Rectangle(new Point(1001, 597), new Size(310, 139)); // Example coordinates and size
            quitArea = new Rectangle(new Point(576, 33), new Size(307, 119)); // Example coordinates and size

            // Hook up the click event
            axWindowsMediaPlayer1.ClickEvent += axWindowsMediaPlayer1_ClickEvent;
        }

        private void axWindowsMediaPlayer1_ClickEvent(object sender, _WMPOCXEvents_ClickEvent e)
        {
            Point clickPoint = new Point(e.fX, e.fY);

            // Check if the click is within any defined rectangles
            if (hitArea.Contains(clickPoint))
            {
                MessageBox.Show("Hit area clicked");
                // Handle hit area click
            }
            else if (standArea.Contains(clickPoint))
            {
                MessageBox.Show("Stand area clicked");
                // Handle stand area click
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
    }
}
