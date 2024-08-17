  > [!warning]  blackjack.cs does not need a desginer file
```csharp
using System;
using System.Collections.Generic;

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

        // Initialize deck with all cards using the new naming system
        private void initialize_deck()
        {
            deck = new List<string>();
            string[] suits = { "H", "D", "C", "S" }; // Hearts, Diamonds, Clubs, Spades
            string[] ranks = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };

            foreach (string suit in suits)
            {
                foreach (string rank in ranks)
                {
                    deck.Add($"{rank}{suit}");
                }
            }
        }

        // Reset the deck to its initial state
        public void ResetDeck()
        {
            initialize_deck();
        }

        // Generate a random card and remove it from the deck
        private string generate_card()
        {
            if (deck.Count == 0)
            {
                ResetDeck(); // Reset the deck if it's empty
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

        // Get the image path for a card
        public string get_card_image(string card)
        {
            return $"images/{card}.jpg";
        }

        // Start a new round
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

        // Deal initial cards to player and dealer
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

        // Player hits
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
                    end_round("Player busts!");
                }
                else if (player_total == 21)
                {
                    player_blackjack = true;
                    end_round("Player has blackjack!");
                }
            }
        }

        // Player stands
        public void PlayerStand()
        {
            if (!player_bust && !player_blackjack)
            {
                dealer_turn();
            }
        }

        // Dealer's turn to hit until reaching 17 or more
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
                    end_round("Dealer busts!");
                }
                else if (dealer_total == 21)
                {
                    dealer_blackjack = true;
                    end_round("Dealer has blackjack!");
                }
            }
        }

        // Update the totals for player and dealer
        private void update_totals()
        {
            player_total = calculate_total(player_cards);
            dealer_total = calculate_total(dealer_cards);
        }

        // Calculate the total value of a hand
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

        // Check for blackjack at the start of the round
        private void check_blackjack()
        {
            player_blackjack = player_total == 21;
            dealer_blackjack = dealer_total == 21;

            if (player_blackjack && dealer_blackjack)
            {
                end_round("Both player and dealer have blackjack! It's a tie.");
            }
            else if (player_blackjack)
            {
                end_round("Player has blackjack!");
            }
            else if (dealer_blackjack)
            {
                end_round("Dealer has blackjack!");
            }
        }

        // End the round and determine the winner
        public void EndRound()
        {
            if (!player_blackjack && !player_bust)
            {
                dealer_turn();
            }

            if (player_bust)
            {
                end_round("Player busts!");
            }
            else if (dealer_bust)
            {
                end_round("Dealer busts!");
            }
            else if (player_total > dealer_total)
            {
                end_round("Player wins!");
            }
            else if (player_total < dealer_total)
            {
                end_round("Dealer wins!");
            }
            else
            {
                end_round("It's a tie!");
            }
        }
        public int GetPlayerTotal()
        {
            return player_total;
        }

        // Add this method to get the dealer's total hand value
        public int GetDealerTotal()
        {
            return dealer_total;
        }

        // Handle the end of the round with a message
        private void end_round(string message)
        {
            Console.WriteLine(message);
        }

        // Get the current state of the game
        public (List<string> playerCards, List<string> dealerCards, int playerTotal, int dealerTotal, bool playerBust, bool dealerBust, bool playerBlackjack, bool dealerBlackjack) GetGameState()
        {
            return (new List<string>(player_cards), new List<string>(dealer_cards), player_total, dealer_total, player_bust, dealer_bust, player_blackjack, dealer_blackjack);
        }
    }
}
