package TheForLoopPack;

public class TheForLoop {
    public static void main(String[] args) {
        for(double rate = 7.5; rate <= 10.0; rate += 0.25){
            double interestAmount = calculateInterest(100, rate);
            if(interestAmount > 8.5){
                break;
            }
            System.out.println("The interest for a 10,000 dollar investment at " + rate + "% is $" + interestAmount);
        }
        }   


public static double calculateInterest(double amount, double interestRate){
    return (amount * (interestRate / 100));
}
        }


