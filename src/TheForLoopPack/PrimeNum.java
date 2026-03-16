package TheForLoopPack;

public class PrimeNum {
    public static void main(String[] args) {
        int counter = 0;
        for (int i = 0;  i<= 50 ; i++) {
            if(isPrime(i)){
                System.out.println("number "+i+" is a prime number");
                counter++;
                if(counter==3){
                    System.out.println("There are 3 prime numbers");
                    break;
                }
            }
        }
    }
    public static boolean isPrime(int wholeNumber){
        if(wholeNumber<=2){
            return wholeNumber==2;
        }
        for (int divisor = 2;  divisor <= wholeNumber /2 ; divisor++) {
            if(wholeNumber%divisor==0){
                return false;
            }
        }
        return true;
    }
}
