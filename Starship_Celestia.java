package Starship_Celestia;
import java.util.Scanner;
public class Starship_Celestia {
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter cosmic energy level: ");
        double energy = input.nextDouble();

        if (energy == 0.0) {
            System.out.println("Zero");
        } else {
            if (energy > 0) {
                System.out.print("Positive");
            } else {
                System.out.print("Negative");
            }

            double absValue = Math.abs(energy);
            if (absValue < 1.0) {
                System.out.println(" small");
            } else if (absValue > 1000000.0) {
                System.out.println(" large");
            } else {
                System.out.println();
            }
        }
    }

}