```csharp
using System;
using System.Collections.Generic;
using System.Windows.Forms;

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

        public blackjack()
        {
            random = new Random();
            player_cards = new List<string>();
            dealer_cards = new List<string>();
            initialize_deck();
            round_ended = false;
        }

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

        public void ResetDeck()
        {
            initialize_deck();
        }

        private string generate_card()
        {
            if (deck.Count == 0)
            {
                ResetDeck();
                if (deck.Count == 0)
                {
                    throw new InvalidOperationException("Deck is empty and could not be reset.");
                }
            }

            int index = random.Next(deck.Count);
            string card = deck[index];
            deck.RemoveAt(index);
            return card;
        }

        public string get_card_image(string card)
        {
            return $"images/{card}.jpg";
        }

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
            round_ended = false; // Reset round_ended flag

            deal_initial_cards();
            check_blackjack();
        }

        private void deal_initial_cards()
        {
            for (int i = 0; i < 2; i++)
            {
                player_cards.Add(generate_card());
                dealer_cards.Add(generate_card());
            }

            update_totals();
        }

        public void PlayerHit()
        {
            if (!player_bust && !player_blackjack && !round_ended)
            {
                player_cards.Add(generate_card());
                update_totals();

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

        public void PlayerStand()
        {
            if (!player_bust && !player_blackjack && !round_ended)
            {
                dealer_turn();
                EndRound();
            }
        }

        private void dealer_turn()
        {
            while (dealer_total < 17)
            {
                dealer_cards.Add(generate_card());
                update_totals();

                if (dealer_total > 21)
                {
                    dealer_bust = true;
                    break;
                }
                else if (dealer_total == 21)
                {
                    dealer_blackjack = true;
                    break;
                }
            }
        }

        private void update_totals()
        {
            player_total = calculate_total(player_cards);
            dealer_total = calculate_total(dealer_cards);
        }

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
                        break;
                    default:
                        value = int.Parse(rank);
                        break;
                }

                total += value;
                if (rank == "A") ace_count++;
            }

            while (total > 21 && ace_count > 0)
            {
                total -= 10;
                ace_count--;
            }

            return total;
        }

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

        public void EndRound()
        {
            EndRound(null);
        }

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
            }
        }

        private void ShowEndRoundMessage(string message)
        {
            string playerCards = string.Join(", ", player_cards);
            string dealerCards = string.Join(", ", dealer_cards);
            string roundMessageDisplay = $"{message}\n\nPlayer's cards: {playerCards} (Total: {player_total})\nDealer's cards: {dealerCards} (Total: {dealer_total})";
            MessageBox.Show(roundMessageDisplay, "Game Over", MessageBoxButtons.OK, MessageBoxIcon.Information);
        }

        public string GetRoundMessage()
        {
            return round_ended ? "Game Over" : string.Empty;
        }

        public int GetPlayerTotal()
        {
            return player_total;
        }

        public int GetDealerTotal()
        {
            return dealer_total;
        }

        public List<string> GetDealerCards()
        {
            return new List<string>(dealer_cards);
        }

        public List<string> GetUserCards()
        {
            return new List<string>(player_cards);
        }

        public (List<string> playerCards, List<string> dealerCards, int playerTotal, int dealerTotal, bool playerBust, bool dealerBust, bool playerBlackjack, bool dealerBlackjack) GetGameState()
        {
            return (new List<string>(player_cards), new List<string>(dealer_cards), player_total, dealer_total, player_bust, dealer_bust, player_blackjack, dealer_blackjack);
        }
    }
}
