using System;
using System.Collections.Generic;
using System.Windows.Forms;
using System.Data.SqlClient; // Required for database operations
using System.IO;

namespace blackjax
{
    internal class blackjack
    {
        private List<string> deck;
        private Random random;
        private List<string> player_cards;
        private List<string> dealer_cards;
        private int player_total;
        private int dealer_total;
        private bool player_blackjack;
        private bool dealer_blackjack;
        private bool player_bust;
        private bool dealer_bust;
        private bool round_ended; // Flag to track if the round has ended
        private Label playerTotalLabel; // Reference to the player's total label
        private int round_number = 1; // Keep track of the round number

        // Constructor accepting the player's total label
        public blackjack(Label playerTotalLabel)
        {
            this.playerTotalLabel = playerTotalLabel;
            random = new Random();
            player_cards = new List<string>();
            dealer_cards = new List<string>();
            initialize_deck();
            round_ended = false;
        }

        // Method to initialize the deck
        private void initialize_deck()
        {
            deck = new List<string>();
            string[] suits = { "H", "D", "C", "S" };
            string[] ranks = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };

            foreach (string suit in suits)
            {
                foreach (string rank in ranks)
                {
                    deck.Add($"{rank}{suit}");
                }
            }
        }

        // Generate a random card from the deck
        private string generate_card()
        {
            if (deck.Count == 0)
            {
                ResetDeck();
            }

            int index = random.Next(deck.Count);
            string card = deck[index];
            deck.RemoveAt(index);
            return card;
        }

        // Method to reset the deck when it's empty
        private void ResetDeck()
        {
            initialize_deck(); // Re-initialize the deck
        }

        // Method to get the card image
        public string get_card_image(string card)
        {
            string relativePath = $"images/{card}.jpg";
            string absolutePath = $@"C:\Users\DEV\source\repos\blackjax\bin\Debug\inventory\images\{card}.jpg";

            if (System.IO.File.Exists(relativePath))
            {
                return relativePath;
            }
            else
            {
                return absolutePath;
            }
        }

        // Start a new round and reset the game state
        public void StartNewRound()
        {
            player_cards.Clear();
            dealer_cards.Clear();
            player_total = 0;
            dealer_total = 0;
            player_blackjack = false;
            dealer_blackjack = false;
            player_bust = false;
            dealer_bust = false;
            round_ended = false;

            deal_initial_cards();
            check_blackjack();
        }

        // Deal initial cards to player and dealer
        private void deal_initial_cards()
        {
            for (int i = 0; i < 2; i++)
            {
                player_cards.Add(generate_card());
                dealer_cards.Add(generate_card());
            }

            update_totals();
            UpdatePlayerTotalLabel();
        }

        // Player hits and receives a new card
        public void PlayerHit()
        {
            if (!player_bust && !player_blackjack && !round_ended)
            {
                player_cards.Add(generate_card());
                update_totals();
                UpdatePlayerTotalLabel();

                if (player_total > 21)
                {
                    player_bust = true;
                    EndRound("Player busts!");
                }
                else if (player_total == 21)
                {
                    player_blackjack = true;
                    EndRound("Player has blackjack!");
                }
            }
        }

        // Player stands and ends their turn
        public void PlayerStand()
        {
            if (!player_bust && !player_blackjack && !round_ended)
            {
                dealer_turn();
                EndRound();
            }
        }

        // Dealer takes their turn
        private void dealer_turn()
        {
            while (dealer_total < 17)
            {
                dealer_cards.Add(generate_card());
                update_totals();
            }

            if (dealer_total > 21)
            {
                dealer_bust = true;
            }
            else if (dealer_total == 21)
            {
                dealer_blackjack = true;
            }
        }

        // Update the totals for player and dealer
        private void update_totals()
        {
            player_total = calculate_total(player_cards);
            dealer_total = calculate_total(dealer_cards);
        }

        // Calculate the total value of cards in hand
        private int calculate_total(List<string> cards)
        {
            int total = 0;
            int ace_count = 0;

            foreach (var card in cards)
            {
                string rank = card.Substring(0, card.Length - 1);
                int value;

                switch (rank)
                {
                    case "J":
                    case "Q":
                    case "K":
                        value = 10;
                        break;
                    case "A":
                        value = 11;
                        ace_count++;
                        break;
                    default:
                        value = int.Parse(rank);
                        break;
                }

                total += value;
            }

            while (total > 21 && ace_count > 0)
            {
                total -= 10;
                ace_count--;
            }

            return total;
        }

        // Check if there is a blackjack for player or dealer
        private void check_blackjack()
        {
            player_blackjack = player_total == 21;
            dealer_blackjack = dealer_total == 21;

            if (player_blackjack && dealer_blackjack)
            {
                EndRound("Both player and dealer have blackjack! It's a tie.");
            }
            else if (player_blackjack)
            {
                EndRound("Player has blackjack!");
            }
            else if (dealer_blackjack)
            {
                EndRound("Dealer has blackjack!");
            }
        }

        // End the current round
        public void EndRound()
        {
            EndRound(null);
        }

        // End round with a specific message
        private void EndRound(string message)
        {
            if (round_ended) return; // Avoid multiple endings

            round_ended = true;

            if (!player_bust && !player_blackjack && !dealer_blackjack)
            {
                if (!dealer_bust)
                {
                    if (player_total > dealer_total)
                    {
                        message = "Player wins!";
                    }
                    else if (player_total < dealer_total)
                    {
                        message = "Dealer wins!";
                    }
                    else
                    {
                        message = "It's a tie!";
                    }
                }
                else
                {
                    message = "Dealer busts! Player wins!";
                }
            }

            if (message != null)
            {
                ShowEndRoundMessage(message);
                SaveRoundToDatabase(message); // Save round result to the database
                round_number++; // Increment round number after each round ends
            }
        }

        // Display the end-of-round message
        private void ShowEndRoundMessage(string message)
        {
            string playerCards = string.Join(", ", player_cards);
            string dealerCards = string.Join(", ", dealer_cards);
            string roundMessageDisplay = $"{message}\n\nPlayer's cards: {playerCards} (Total: {player_total})\nDealer's cards: {dealerCards} (Total: {dealer_total})";
            MessageBox.Show(roundMessageDisplay, "Game Over", MessageBoxButtons.OK, MessageBoxIcon.Information);
        }

        // Update the player's total label
        private void UpdatePlayerTotalLabel()
        {
            if (playerTotalLabel != null)
            {
                playerTotalLabel.Text = $"{player_total}";
            }
        }

        // Method to save round results to the database
        private void SaveRoundToDatabase(string result)
        {
            string relativePath = @"Database1.mdf";
            string absolutePath = @"E:\A5EV5C\blackjax\blackjax\Database1.mdf";
            string connectionString;

            // Check if the relative path exists, if not use absolute path
            if (File.Exists(relativePath))
            {
                connectionString = @"Data Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=" + relativePath + ";Integrated Security=True";
            }
            else if (File.Exists(absolutePath))
            {
                connectionString = @"Data Source=(LocalDB)\MSSQLLocalDB;AttachDbFilename=" + absolutePath + ";Integrated Security=True";
            }
            else
            {
                throw new FileNotFoundException("Database file not found at either relative or absolute path.");
            }

            using (SqlConnection connection = new SqlConnection(connectionString))
            {
                connection.Open();

                string query = "INSERT INTO Table (RoundNumber, PlayerTotal, DealerTotal, PlayerCards, DealerCards, Result) " +
                               "VALUES (@RoundNumber, @PlayerTotal, @DealerTotal, @PlayerCards, @DealerCards, @Result)";

                using (SqlCommand command = new SqlCommand(query, connection))
                {
                    command.Parameters.AddWithValue("@RoundNumber", round_number);
                    command.Parameters.AddWithValue("@PlayerTotal", player_total);
                    command.Parameters.AddWithValue("@DealerTotal", dealer_total);
                    command.Parameters.AddWithValue("@PlayerCards", string.Join(", ", player_cards));
                    command.Parameters.AddWithValue("@DealerCards", string.Join(", ", dealer_cards));
                    command.Parameters.AddWithValue("@Result", result);

                    command.ExecuteNonQuery();
                }
            }
        }

        // Method to get the current game state
        public string GetGameState()
        {
            string gameState = $"Round: {round_number}, Player Total: {player_total}, Dealer Total: {dealer_total}, " +
                               $"Player Cards: {string.Join(", ", player_cards)}, Dealer Cards: {string.Join(", ", dealer_cards)}, " +
                               $"Player Bust: {player_bust}, Dealer Bust: {dealer_bust}, " +
                               $"Player Blackjack: {player_blackjack}, Dealer Blackjack: {dealer_blackjack}";
            return gameState;
        }
    }
}
