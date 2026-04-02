

import java.util.*;
import javax.swing.*;


public class terminalInput2 {
   public static void main(String args[]) {
   // Declare Your Variables.
   
   String name, hobby;
   
   Scanner input = new Scanner(System.in);
   
   // Take in Input
   
   System.out.println("What is your name?: ");
   name = input.nextLine();
      
   System.out.println("What is your Hobby?: ");
   hobby = input.nextLine();
   
   // Output the Input User Gave
   /*
   JOptionPane.showMessageDialog(null, "Hello " + name + "!");
   JOptionPane.showMessageDialog(null, hobby + " is so cool!");
   */
   System.out.println("Hello "+name + "!\n"+hobby + " is so cool!");
   }
}