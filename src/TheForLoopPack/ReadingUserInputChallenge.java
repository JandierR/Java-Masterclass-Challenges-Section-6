package TheForLoopPack;

import java.util.Scanner;

public class ReadingUserInputChallenge {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int min = 0;
        int max = 0;
        int loopCount;

        System.out.println("Enter the loops size: ");
        loopCount = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i <= loopCount; i++) {

            System.out.println("Enter a number ");
            String nextNumber = scanner.nextLine();
            try {
                int number = Integer.parseInt(nextNumber);
                if (i == 0 || number < min) {
                    min = number;
                }
                if (i == 0 || number > max) {
                    max = number;
                }
            } catch (NumberFormatException nfe) {
                System.out.println(nfe.getMessage());
            }
            if (loopCount == i) {
                System.out.println("The MIN number = " + min + " and the MAX number = " + max);
            }
        }


    }
}
