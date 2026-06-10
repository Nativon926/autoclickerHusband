import java.awt.*;
import java.awt.event.InputEvent;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to miranda's auto clicker");

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a time for hits in seconds: ");

        int interval = input.nextInt();

        interval *= 1000;

        System.out.println("Thank you. Exit the program to stop");

        try {
            while(true) {
                Robot rob = new Robot();
                int button = InputEvent.BUTTON1_DOWN_MASK;
                rob.mousePress(button);
                Thread.sleep(400);
                rob.mouseRelease(button);
                Thread.sleep( interval);
                System.out.println("Click");
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}