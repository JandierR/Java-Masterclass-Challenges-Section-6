package TheForLoopPack;

public class DigitSumChallenge {
    public static void main(String[] args) {
        System.out.println("The total sum of the digits is  " + sumDigits(1251));
        System.out.println(isPalindrome(0));

    }

    public static int sumDigits(int number) {
        int sum = 0;

        if (number < 0) {
            return -1;
        }
        if (number > 0) {
            do {
                sum += number % 10; //Taking the last digit and adding it
                // Then
                number = number / 10; //Change the number to the remaining digits
            } while (number != 0);
        }
        return sum;


    }

    public static boolean isPalindrome(int number) {
        int originalNumber = number;
        int reverse = 0;
        int lastDigit = 0;
        while (number != 0) //It won't stop until the number reaches zero.
        {
            lastDigit = number % 10; //This lets me take the last digit of "number".
            reverse = reverse * 10; //This multiplies reverse by "10" so afterward I can add the last digit number.
            reverse = reverse + lastDigit; //That's what I said before; this adds the last digit so it can appear in order as the number variable.
            number = number / 10; //Then, this code will let me divide by ten the number, so I can get to the new digit.
        }
        if(reverse != originalNumber){
            return false;
        }
        else{
            return true;
        }
    }
}


