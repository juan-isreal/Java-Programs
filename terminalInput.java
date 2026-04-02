
import java.util.*;
import javax.swing.*;

public class terminalInput {
   public static void main(String args[]) {
      
      // Declare Variables
      
      String name, hobby;
      
      Scanner sc = new Scanner(System.in);
      
      // Take in the input
      
      System.out.print("What is your name/hobby seperated with a space between them? ");
      
      name = sc.next();
      hobby = sc.next();
      
      // Output the input given
      
      System.out.println("Hello "+name +"!\nI love doing "+hobby +" too!");
      
      
      
   }
}