/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package card;

/** Jaclyn Thompson
 * Student Number: 991601363
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author srinivsi
 */

import java.util.Random;
import java.util.Scanner;

public class CardTrick {
    
    public static void main(String[] args)
    {
        Random random = new Random();
        Card[] magicHand = new Card[7];
        
        for (int i=0; i<magicHand.length; i++)
        {
            Card c = new Card();
            //c.setValue(insert call to random number generator here)
            //Generates a number between 1-13
            c.setValue(random.nextInt(13) + 1);
            //c.setSuit(Card.SUITS[insert call to random number between 0-3 here])
            //Generates a number between 0-3 [0,1,2,3]
            c.setSuit(Card.SUITS[random.nextInt(4)]);
            magicHand[i] = c;
        }

        Card luckyCard = new Card();
        luckyCard.setValue(4);
        luckCard.setSuit("Hearts");
        
        Scanner input = new Scanner(System.in);
        System.out.println("Pick a card! Any card! (Must be a value between 1-13.): ");
        
        int userValue = input.nextInt();
        input.nextLine();
        
        System.out.println("Enter the suit (Hearts, Diamonds, Spades or Clubs): ");
        String userSuit = input.nextLine();
        
        Card userCard = new Card();
        userCard.setValue(userValue);
        userCard.setSuit(userSuit);
        
        // and search magicHand here
        boolean found = false;
        for (Card c : magicHand)
        {
            if (c.getValue() == userCard.getValue() && 
                c.getSuit().equalsIgnoreCase(userCard.getSuit()))
            {
                found = true;
                break;
            }
        }
        
        //Then report the result here
                if (found)
        {
            System.out.println("Your card is in the magic hand!");
        }
        else
        {
            System.out.println("Sorry, your card is not in the magic hand.");
        }
        // add one luckcard hard code 2,clubs
        Card luckyCard = new Card();
        luckyCard.setValue(2);
        luckyCard.setSuit("Clubs");
        
        if (userCard.getValue() == luckyCard.getValue() && 
            userCard.getSuit().equalsIgnoreCase(luckyCard.getSuit()))
        {
            System.out.println("You found the lucky card " + luckyCard.getValue() + "of " + luckyCard.getSuit() + ".");
        }
    }  
}
