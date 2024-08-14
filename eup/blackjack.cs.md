  > [!warning]  blackjack.cs does not need a desginer file
```csharp
using System;
using System.Collections.Generic;
using System.IO;

namespace blackjack_by_PR7BZ
{
    internal class blackjack
    {
        private List<string> deck;
        private Random random;

        public blackjack()
        {
            random = new Random();
            initialize_deck();
            shuffle_deck();
        }

        // Initialize deck with all cards
        private void initialize_deck()
        {
            deck = new List<string>();
            string[] suits = { "H", "D", "C", "S" }; // Hearts, Diamonds, Clubs, Spades
            string[] ranks = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A" };

            foreach (string suit in suits)
            {
                foreach (string rank in ranks)
                {
                    deck.Add($"{rank}{suit}");
                }
            }
        }

        // Shuffle the deck using Fisher-Yates algorithm
        private void shuffle_deck()
        {
            int n = deck.Count;
            for (int i = n - 1; i > 0; i--)
            {
                int j = random.Next(i + 1);
                string temp = deck[i];
                deck[i] = deck[j];
                deck[j] = temp;
            }
        }

        // Reset the deck to its initial state and shuffle it
        public void reset_deck()
        {
            initialize_deck();
            shuffle_deck();
        }

        // Generate a random card and remove it from the deck
        public string generate_card()
        {
            if (deck.Count == 0)
            {
                throw new InvalidOperationException("Deck is empty. Cannot generate a new card.");
            }

            int index = random.Next(deck.Count);
            string card = deck[index];
            deck.RemoveAt(index);
            return card;
        }

        // Get the image path for a card
        public string get_card_image(string card)
        {
            // Relative paths for images
            string oldPath = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "images", $"{card}.jpg");
            string newPath = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "inventory", "images", $"{card}.jpg");

            // Ensure the image path is correct and matches your file structure
            if (File.Exists(oldPath))
            {
                return oldPath;
            }
            else if (File.Exists(newPath))
            {
                return newPath;
            }
            else
            {
                throw new FileNotFoundException("Card image not found.");
            }
        }

        // Calculate the total value of a hand
        public int calculate_total(List<string> cards)
        {
            int total = 0;
            int ace_count = 0;

            foreach (var card in cards)
            {
                if (card == null) continue;

                string rank = card.Substring(0, card.Length - 1); // Extract rank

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

            // Adjust for Aces if total is over 21
            while (total > 21 && ace_count > 0)
            {
                total -= 10;
                ace_count--;
            }

            return total;
        }

        // Optional: Get the current state of the deck
        public List<string> get_deck()
        {
            return new List<string>(deck);
        }
    }
}
