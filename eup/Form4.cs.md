```csharp
using System;
using System.Drawing;
using System.IO;
using System.Windows.Forms;
using AxWMPLib;

namespace Probz_Blackjack
{
    public partial class Form4 : Form
    {
        public Form4()
        {
            InitializeComponent();
            this.Resize += Form4_Resize; // subscribe to the resize event
        }

        private void Form4_Load(object sender, EventArgs e)
        {
            try
            {
                // set up the media player with the relative path
                string mediaFilePath = Path.Combine(Application.StartupPath, "inventory", "gameplay.mp4");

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

                // set form properties
                this.FormBorderStyle = FormBorderStyle.None; // remove form border
                this.WindowState = FormWindowState.Maximized; // maximize the form
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void Form4_Resize(object sender, EventArgs e)
        {
            // adjust elements position when the form is resized, if needed
            // if not needed, you can remove this method
        }
    }
}
