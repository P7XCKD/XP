```csharp
using System;
using System.Drawing;
using System.IO;
using System.Windows.Forms;
using AxWMPLib;
using WMPLib;

namespace blackjax
{
    public partial class Form3 : Form
    {
        private string mediaFilePath = @"C:\Users\DEV\source\repos\blackjax\bin\Debug\inventory\tutorial.mp4";

        public Form3()
        {
            InitializeComponent();
            this.Load += Form3_Load;
            this.FormBorderStyle = FormBorderStyle.None; // remove border
            this.WindowState = FormWindowState.Maximized; // maximize form
        }

        private void Form3_Load(object sender, EventArgs e)
        {
            try
            {
                if (File.Exists(mediaFilePath))
                {
                    axWindowsMediaPlayer1.URL = mediaFilePath;
                    axWindowsMediaPlayer1.settings.setMode("loop", false); // disable loop
                    axWindowsMediaPlayer1.uiMode = "none"; // hide video ui
                    axWindowsMediaPlayer1.stretchToFit = true; // stretch video to fit the form
                    axWindowsMediaPlayer1.PlayStateChange += AxWindowsMediaPlayer1_PlayStateChange;
                }
                else
                {
                    MessageBox.Show("Media file not found: " + mediaFilePath, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void AxWindowsMediaPlayer1_PlayStateChange(object sender, _WMPOCXEvents_PlayStateChangeEvent e)
        {
            // check if the media player has reached the end of the video
            if (e.newState == (int)WMPPlayState.wmppsMediaEnded)
            {
                OpenForm4();
            }
        }

        private void OpenForm4()
        {
            Form4 form4 = new Form4();
            form4.Show();
            this.Hide();
        }
    }
}
