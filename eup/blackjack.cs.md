using System.Collections.Generic;
using System.Windows.Forms;
using System;

namespace blackjax
{
    internal class blackjack
    {
        private List<string> deck;
        private Random random;
        private List<string> playerCards;
        private List<string> dealerCards;
        private int playerTotal;
        private int dealerTotal;
        private bool playerBlackjack;
        private bool dealerBlackjack;
        private bool playerBust;
        private bool dealerBust;
        private string roundMessage;

        public blackjack()
        {
            random = new Random();
            playerCards = new List<string>();
            dealerCards = new List<string>();
            InitializeDeck();
        }

        private void InitializeDeck()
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
            InitializeDeck();
        }

        private string GenerateCard()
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

        public string GetCardImage(string card)
        {
            return $"images/{card}.jpg";
        }

        public void StartNewRound()
        {
            playerCards.Clear();
            dealerCards.Clear();
            playerTotal = 0;
            dealerTotal = 0;
            playerBlackjack = false;
            dealerBlackjack = false;
            playerBust = false;
            dealerBust = false;
            roundMessage = string.Empty;

            DealInitialCards();
            CheckBlackjack();
        }

        private void DealInitialCards()
        {
            for (int i = 0; i < 2; i++)
            {
                playerCards.Add(GenerateCard());
                dealerCards.Add(GenerateCard());
            }

            UpdateTotals();
        }

        public void PlayerHit()
        {
            if (!playerBust && !playerBlackjack)
            {
                playerCards.Add(GenerateCard());
                UpdateTotals();

                if (playerTotal > 21)
                {
                    playerBust = true;
                    EndRound("Player busts!");
                }
                else if (playerTotal == 21)
                {
                    playerBlackjack = true;
                    EndRound("Player has blackjack!");
                }
            }
        }

        public void PlayerStand()
        {
            if (!playerBust && !playerBlackjack)
            {
                DealerTurn();
                EndRound();
            }
        }

        private void DealerTurn()
        {
            while (dealerTotal < 17)
            {
                dealerCards.Add(GenerateCard());
                UpdateTotals();

                if (dealerTotal > 21)
                {
                    dealerBust = true;
                    break;
                }
                else if (dealerTotal == 21)
                {
                    dealerBlackjack = true;
                    break;
                }
            }
        }

        private void UpdateTotals()
        {
            playerTotal = CalculateTotal(playerCards);
            dealerTotal = CalculateTotal(dealerCards);
        }

        private int CalculateTotal(List<string> cards)
        {
            int total = 0;
            int aceCount = 0;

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
                        aceCount++;
                        break;
                    default:
                        value = int.Parse(rank);
                        break;
                }

                total += value;
            }

            while (total > 21 && aceCount > 0)
            {
                total -= 10;
                aceCount--;
            }

            return total;
        }

        private void CheckBlackjack()
        {
            playerBlackjack = playerTotal == 21;
            dealerBlackjack = dealerTotal == 21;

            if (playerBlackjack && dealerBlackjack)
            {
                EndRound("Both player and dealer have blackjack! It's a tie.");
            }
            else if (playerBlackjack)
            {
                EndRound("Player has blackjack!");
            }
            else if (dealerBlackjack)
            {
                EndRound("Dealer has blackjack!");
            }
        }

        public void EndRound()
        {
            if (!playerBust && !playerBlackjack && !dealerBlackjack)
            {
                if (!dealerBust)
                {
                    if (playerTotal > dealerTotal)
                    {
                        roundMessage = "Player wins!";
                    }
                    else if (playerTotal < dealerTotal)
                    {
                        roundMessage = "Dealer wins!";
                    }
                    else
                    {
                        roundMessage = "It's a tie!";
                    }
                }
                else
                {
                    roundMessage = "Dealer busts! Player wins!";
                }

                DisplayEndRoundMessage(roundMessage);
            }
        }

        private void EndRound(string message)
        {
            roundMessage = message;
            DisplayEndRoundMessage(roundMessage);
        }

        private void DisplayEndRoundMessage(string message)
        {
            string playerCardsDisplay = string.Join(", ", playerCards);
            string dealerCardsDisplay = string.Join(", ", dealerCards);
            string roundMessageDisplay = $"{message}\n\nPlayer's cards: {playerCardsDisplay} (Total: {playerTotal})\nDealer's cards: {dealerCardsDisplay} (Total: {dealerTotal})";
            MessageBox.Show(roundMessageDisplay, "Game Over", MessageBoxButtons.OK, MessageBoxIcon.Information);
        }

        public string GetRoundMessage()
        {
            return roundMessage;
        }

        public int GetPlayerTotal()
        {
            return playerTotal;
        }

        public int GetDealerTotal()
        {
            return dealerTotal;
        }

        public List<string> GetDealerCards()
        {
            return new List<string>(dealerCards);
        }

        public (List<string> playerCards, List<string> dealerCards, int playerTotal, int dealerTotal, bool playerBust, bool dealerBust, bool playerBlackjack, bool dealerBlackjack) GetGameState()
        {
            return (new List<string>(playerCards), new List<string>(dealerCards), playerTotal, dealerTotal, playerBust, dealerBust, playerBlackjack, dealerBlackjack);
        }
    }
}
