> [!caution] Mappin Mechanism
> tested screen resolution: 1366 * 768
college pc file location format: E:\A5EV5C\blackjax\blackjax\bin\Debug\inventory\intro.mp4
above is just an example
quit button no work in form4 reason unknown, esc button functionality instead of quit
### CARDS IMAGES EXTRACTION WORKING PROPERLY NOT TESTED YET


PRIORITY FAST WORK
DESGINING CANVA TUTORIAL



- [ ] need to clear geneate card array after every round in form4
- [ ]  test relative path working in another pc
- [ ]  add images for card and readjust code again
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

coords part
tested screen resolution: 1366 * 768

573,28 start point
906,145 end point of rectangle A
this is quit button which will exit the game back to main menu (i.e is form2)(this will also abandon form5 operations and form6 and will reset everything back to normal)


1218,41 start point
1295,121 end point of rectangle B
this is where we will use label to display number of rounds inside this specific coordinates


991,163 start point
1112,216 end point of rectangle C
this is where the user total card value label will be used

105,405 start point
529,615 end point of rectangle D
this is where, we will show the dealer upcard inside this specific coordinates





604.245 start point
1276,610 end point of rectangle E
this is where we will show user all cards as they update inside this specific coordinates


603,624 start point
818,738 end point of rectangle F
this is where the hit button is located, when click it will perform the hit work

1012,612 start point
1311,736 end point of  rectangle G
this is where the stand button is located, when click it will perform the stand work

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
14. HIDDEN CARD = e
    
likewise for other ranks
for example Queen of club will be = QC
and so on, this are the names of cards on how they are saved , follow this naming system
also all are .jpg files

***
![image](.attachments/80fef528f4ee09f3b6346b6fa190e7c6dddb675f.png) 
