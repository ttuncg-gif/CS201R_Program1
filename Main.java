import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    // create variables
    Scanner scanner = new Scanner(System.in);
    int inValue;

    // practice input
    System.out.println("Please enter your next value: ");
    inValue = scanner.nextInt();
    System.out.println("Why did you enter " + inValue + "?");

    // setting up other variable types
    char letter = 'A';
    String words = "The Words";

    // LECTURE 1
    // add code to input a string replacing the variable "words"
    scanner.nextLine(); // consume leftover newline
    System.out.println("Enter a sentence: ");
    words = scanner.nextLine();

    // print the string
    System.out.println("You entered: " + words);

    // add code to input a new value for the variable "letter"
    System.out.println("Enter a single letter grade (A-F): ");
    letter = scanner.next().charAt(0);

    // LECTURE 2
    if (letter == 'A' || letter == 'B') {
      System.out.println("You did GREAT!");
    } else if (letter == 'C') {
      System.out.println("You did GOOD!");
    } else if (letter == 'D' || letter == 'F') {
      System.out.println("Try again");
    } else {
      System.out.println("Incorrect value");
    }

    // LECTURE 1
    // this is demonstrating different values
    System.out.println("\u03B1" + "   " + 0b1111);

    // LECTURE 1
    // formatting values for output
    double value = 16.404674;
    System.out.printf("Value is $%4.2f", value);

    scanner.close();
  }
}
