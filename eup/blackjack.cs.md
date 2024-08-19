  > [!warning]  blackjack.cs does not need a desginer file
```csharp
using System;
using System.Collections.Generic;
using System.Windows.Forms; // For MessageBox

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

        public blackjack()
        {
            random = new Random();
            player_cards = new List<string>();
            dealer_cards = new List<string>();
            initialize_deck();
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

            deal_initial_cards();
            check_blackjack();
        }

        private void deal_initial_cards()
        {
            for (int i = 0; i < 2; i++)
            {
                string card = generate_card();
                if (card != null) player_cards.Add(card);
                card = generate_card();
                if (card != null) dealer_cards.Add(card);
            }

            update_totals();
        }

        public void PlayerHit()
        {
            if (!player_bust && !player_blackjack)
            {
                string card = generate_card();
                if (card != null) player_cards.Add(card);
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
            if (!player_bust && !player_blackjack)
            {
                dealer_turn();
            }
        }

        private void dealer_turn()
        {
            if (!dealer_bust && !dealer_blackjack)
            {
                while (dealer_total < 17)
                {
                    string card = generate_card();
                    if (card != null) dealer_cards.Add(card);
                    update_totals();
                }

                if (dealer_total > 21)
                {
                    dealer_bust = true;
                    EndRound("Dealer busts!");
                }
                else if (dealer_total == 21)
                {
                    dealer_blackjack = true;
                    EndRound("Dealer has blackjack!");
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
                if (card == null) continue;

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
            if (!player_blackjack && !player_bust)
            {
                dealer_turn();
            }

            if (player_bust)
            {
                EndRound("Player busts!");
            }
            else if (dealer_bust)
            {
                EndRound("Dealer busts!");
            }
            else if (player_total > dealer_total)
            {
                EndRound("Player wins!");
            }
            else if (player_total < dealer_total)
            {
                EndRound("Dealer wins!");
            }
            else
            {
                EndRound("It's a tie!");
            }
        }

        private void EndRound(string message)
        {
            // Debugging message box
            string playerCards = string.Join(", ", player_cards);
            string dealerCards = string.Join(", ", dealer_cards);
            string roundMessage = $"{message}\n\nPlayer's cards: {playerCards} (Total: {player_total})\nDealer's cards: {dealerCards} (Total: {dealer_total})";
            MessageBox.Show(roundMessage, "Game Over", MessageBoxButtons.OK, MessageBoxIcon.Information);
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

        public (List<string> playerCards, List<string> dealerCards, int playerTotal, int dealerTotal, bool playerBust, bool dealerBust, bool playerBlackjack, bool dealerBlackjack) GetGameState()
        {
            return (new List<string>(player_cards), new List<string>(dealer_cards), player_total, dealer_total, player_bust, dealer_bust, player_blackjack, dealer_blackjack);
        }
    }
}
