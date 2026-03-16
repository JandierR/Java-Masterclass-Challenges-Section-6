package TheForLoopPack;

public class IsEvenNumberChallenge {
    public static void main(String[] args){
        int number = 4;
        int finalNumber = 20;
        int totalEven = 0;
        int totalOdd = 0;
        while(number <= finalNumber) {
                number++;
                if(isEvenNumber(number)){
                totalEven++;
                }
                else if(totalEven == 5){
                    break;
                }
                if(!isEvenNumber(number)){
                    totalOdd++;
                    continue;
                }
                System.out.println("The even number is " + number);

        }
                System.out.println("The total number of EVEN numbers is " + totalEven);
                System.out.println("The total number of ODD numbers is " + totalOdd);
    }
    public static boolean isEvenNumber(int number){
        if(number % 2 == 0){
            return true;
        }
        else{
            return false;
        }
    }
}
