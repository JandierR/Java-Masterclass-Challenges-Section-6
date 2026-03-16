package TheForLoopPack;

public class SumThreeAndFiveChallenge {
    public static void main(String[] args) {

        System.out.println(sumOdd(1, 11));
//        int counter = 0;
//        int sum = 0;
//        for (int i = 1; i <= 1000; i++) {
//            if((i%3==0) && (i%5==0)){
//                counter++;
//                sum = sum+ i;
//                System.out.println("Found some divisible by both 3 and 5 which are " +i);
//            }
//            if( counter ==5){
//                break;
//            }
//    }

    }
    public static boolean isOdd(int number){
        if((number > 0) && (number % 2 == 1)){
            return true;
        }
        else{
            return false;
        }
    }
    public static int sumOdd(int start, int end){
        int sum = 0;
        for(int i = start; i <= end; i++){
            if(isOdd(i)){
                sum += i;
            }
            else if((end < start) || (start <0) || (end < 0)){
                return -1;
            }
        }
        return sum;
    }
}