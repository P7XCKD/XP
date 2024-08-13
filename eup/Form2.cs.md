```csharp
using System;
using System.Windows.Forms;
using AxWMPLib;
using blackjax; // include this for AxWindowsMediaPlayer
using System.IO;
using System.Drawing; // For Image and Rectangle

namespace Probz_Blackjack
{
    public partial class Form2 : Form
    {
        public Form2()
        {
            InitializeComponent();
            this.Resize += Form2_Resize; // subscribe to the resize event
        }

        private void Form2_Load(object sender, EventArgs e)
        {
            try
            {
                // set up the media player with the absolute path
                string mediaFilePath = @"C:\Users\DEV\source\repos\blackjax\bin\Debug\inventory\f2.mp4";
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

                // setup pictureBox1
                pictureBox1.Image = Image.FromFile(@"C:\Users\DEV\source\repos\blackjax\bin\Debug\inventory\back2form1.jpg");
                pictureBox1.SizeMode = PictureBoxSizeMode.StretchImage;
                pictureBox1.Location = new Point(228, 476); // set location
                pictureBox1.Size = new Size(670 - 228, 652 - 476); // set size
            }
            catch (Exception ex)
            {
                MessageBox.Show("An error occurred: " + ex.Message, "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void Form2_Resize(object sender, EventArgs e)
        {
            // adjust picture box position when the form is resized, if needed
            // if not needed, you can remove this method
        }

        private void axWindowsMediaPlayer1_ClickEvent_1(object sender, _WMPOCXEvents_ClickEvent e)
        {
            Form4 form4 = new Form4();
            form4.Show();
            this.Hide();
        }

        private void pictureBox1_Click(object sender, EventArgs e)
        {
            Form1 form1 = new Form1();
            form1.Show();
            this.Hide();
        }
    }
}
