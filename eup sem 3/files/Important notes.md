> [!caution] Mappin Mechanism
> tested screen resolution: 1366 * 768
college pc file location format: E:\A5EV5C\blackjax\blackjax\bin\Debug\inventory\intro.mp4
above is just an example
quit button no work in form4 reason unknown, esc button functionality instead of quit


![image](.attachments/8cc84c6446d1077aed08e1302d0f085da52a2814.png) 

Severity	Code	Description	Project	File	Line	Suppression State
Error		Unable to copy file "obj\Debug\blackjax.exe" to "bin\Debug\blackjax.exe". The process cannot access the file 'bin\Debug\blackjax.exe' because it is being used by another process.	blackjax			
Severity	Code	Description	Project	File	Line	Suppression State
Error		Could not copy "obj\Debug\blackjax.exe" to "bin\Debug\blackjax.exe". Exceeded retry count of 10. Failed. The file is locked by: "blackjax (3996)"	blackjax			


> [!checklist] testing
CURRENT ISUSUE: DEALER TAKES CARD AS GO ON BUT FOR TESTING PURPOSE, THOSE CARDS DONT GET UPDATED, ONCE WE CHECK THIS WORKS WE WILL REUPDATE
and also optimization for sync between images and label


PRIORITY FAST WORK
DESGINING CANVA TUTORIAL



- [x] need to clear geneate card array after every round in form4
- [x]  test relative path working in another pc
- [x]  add images for card and readjust code again
- [x]  presentation for tuotiral working in canva
- [x]  finishing touches of game ui
- [ ]  test trial 

***

## this is for final result window (Form5)
this part remember it for total card value for dealer
screen resolution:  1366 * 768 default for all cases
497,675 START Point
631.703 End point of rectangle A
whatever result it is, we will use label to display it, as this specified coordinates (not sure if this was dealer but let assume dealer total card value for now)

1104,671  start point
1239,705  end point of rectangle B
whatever result it is, we will use label to display it, as this specified coordinates(not sure if this was for user but let assume user total card value for now)

76,393 start point
649,640 end point of rectangle C
this is where we will display all the cards that dealer had inside this coordinates

694,392 start point
1266,641 end point of rectangle D
this is where we will display all the cards that player had inside this coordinates

0,0 start point 
299,125 end point of rectangle E
this is where quit button is located, which will exit the game back to main menu (i.e is form2)(this will also abandon form5 operations and form6 and will reset everything back to normal)

1048,0 start point
1361,149 end point of rectangle F
this is where we will abandon form5 operations and then go back to form4, with round++

> [!caution] May need to change the coordinates of above part
***


## form 4 (gameplay window)

cHere are the extracted coordinates for each defined area in the code:
form4

### **Form4 Coordinates:**

- **Hit Area:**
  - Start Point: (580, 600)
  - End Point: (868, 737)
  - Size: Width = 288, Height = 137

- **Stand Area:**
  - Start Point: (1001, 597)
  - End Point: (1311, 736)
  - Size: Width = 310, Height = 139

- **Round Number Area:**
  - Start Point: (1222, 50)
  - End Point: (1274, 116)
  - Size: Width = 52, Height = 66

- **Total Card Value Area:**
  - Start Point: (986, 171)
  - End Point: (1033, 216)
  - Size: Width = 47, Height = 45

- **User Hand Area:**
  - Start Point: (605, 248)
  - End Point: (1264, 569)
  - Size: Width = 659, Height = 321

- **Dealer Upcard Area:**
  - Start Point: (101, 422)
  - End Point: (531, 600)
  - Size: Width = 430, Height = 178

- **Quit Area:**
  - Start Point: (576, 33)
  - End Point: (883, 152)
  - Size: Width = 307, Height = 119

These coordinates are derived from the `Rectangle` definitions in the `Timer_Tick` method and represent the clickable areas within the form.

***
# cards naming order


1. Ace of Spades = AS
2. King of Spades = KS
3. Queen of Spades =QS
4. Jack of Spades = JS
5. 10 of Spades = 10S
6. 9 of Spades = 9S
7. 8 of Spades = 8S
8. 7 of Spades= 7S
9. 6 of Spades = 6S
10. 5 of Spades = 5S
11. 4 of Spades = 4S
12. 3 of Spades = 3S
13. 2 of Spades = 2S
14. HIDDEN CARD = hidden

    
likewise for other ranks
for example Queen of club will be = QC
and so on, this are the names of cards on how they are saved , follow this naming system
also all are .jpg files

***
![image](.attachments/80fef528f4ee09f3b6346b6fa190e7c6dddb675f.png) 
