package client;

import cards.Card;

import java.awt.Color;
// Why do we use packages?
// to organize code and avoid naming conflicts among classes
//
// What does static mean?
// You do not need an object to call the method
// static - only one

// My main class is client.Driver  public class Main or class Main
public class Driver {
    // add a main method
    public static void main(String[] args) {
        //construct a Card object
        Card newPlayingCard = new Card(Color.RED,"Jack of Hearts");
        Card skipUnoCard = new Card(new Color(255, 124, 34), "Skip");
        Card reverseUnoCard = new Card(Color.YELLOW, "Skip");


        // print out the card in the console
        System.out.println(newPlayingCard.toString());
        System.out.println(skipUnoCard);
        System.out.println(reverseUnoCard);



    }
}
