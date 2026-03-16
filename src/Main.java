public class Main {
//    public static void main(String[] args) {
//        String month = "fdfd";
//        getQuarter(month);
//        char letter = 'a';
//        natoWord(letter);
//        letter = 'B';
//        natoWord(letter);
//        letter = '7';
//        natoWord(letter);
//        letter = 'D';
//        natoWord(letter);
//        letter = 'e';
//        natoWord(letter);
//        printDayOfWeek(0);
//        printDayOfWeek(1);
//        printDayOfWeek(2);
//        printDayOfWeek(3);
//        printDayOfWeek(4);
//        printDayOfWeek(5);
//        printDayOfWeek(6);
//        printDayOfWeek(7);
//
//
//    }
//
//    public static String getQuarter(String month) {
//        return switch (month) {
//            case "January", "february", "March" -> "1st";
//            case "April", "May", "June" -> "2nd";
//            case "July", "August" -> "3rd";
//            case "September", "October" -> "4th";
//            default -> {
//                String badResponse = month + " is not a valid month";
//                yield badResponse;
//            }
//        };
//
//
//    }

    public static char natoWord(char letter) {
        switch (letter) {
            case 'A':
                java.lang.System.out.println("Able");
                break;
            case 'B':
                java.lang.System.out.println("Baker");
                break;
            case 'C':
                java.lang.System.out.println("Charlie");
                break;
            case 'D':
                java.lang.System.out.println("Dog");
                break;
            case 'E':
                java.lang.System.out.println("Easy");
            default:
                java.lang.System.out.println("Not a valid letter");
                break;
        }
        return letter;
    }

    //    public static void printDayOfWeek(int day) {
//        switch (day) {
//            case 0 -> java.lang.System.out.println("The day " + day + " is Sunday");
//            case 1 -> java.lang.System.out.println("The day " + day + " is Monday");
//            case 2 -> java.lang.System.out.println("The day " + day + " is Tuesday");
//            case 3 -> java.lang.System.out.println("The day " + day + " is Wednesday");
//            case 4 -> java.lang.System.out.println("The day " + day + " is Thursday");
//            case 5 -> java.lang.System.out.println("The day " + day + " is Friday");
//            case 6 -> java.lang.System.out.println("The day " + day + " is Saturday");
//            default -> java.lang.System.out.println("Invalid day");
//        }
//    }
    public static void printDayOfWeek(int day) {
        String dayOfWeek = switch (day) {
            case 0 -> "Sunday";
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> " Thursday";
            case 5 -> " Friday";
            case 6 -> " Saturday";
            default -> "Invalid Day";
        };
        System.out.println(day + " stands for " + dayOfWeek);
    }

    //    public static int printDayOfWeek(int anotherDay) {
//
//        if (anotherDay < 0 || anotherDay > 6) {
//            System.out.println("Invalid day");
//        } else if (anotherDay == 0) {
//            System.out.println("The day " + anotherDay + " is Sunday");
//
//        } else if (anotherDay == 1) {
//            System.out.println("The day " + anotherDay + " is Monday");
//        }
//        else if(anotherDay==2){
//        System.out.println("The day " + anotherDay + " is Tuesday");
//        }
//        else if(anotherDay==3){
//            System.out.println("The day " + anotherDay + " is Wednesday");
//        }
//        else if(anotherDay==4){
//            System.out.println("The day " + anotherDay + " is Thursday");
//        }
//        else if(anotherDay==5){
//            System.out.println("The day " + anotherDay + " is Friday");
//        }
//        else if(anotherDay==6){
//            System.out.println("The day " + anotherDay + " is Saturday");
//        }
//        return anotherDay;
//    }
//    public static void printNumberInWord(int number) {
//        switch (number) {
//            case (number < 1) -> {
//            }
//
//        }
//
//
//    }
//
//
//
//
//    public static int getDaysInMonth(int month, int year) {
//        if (year < 1 || year > 9999) {
//            return -1;
//        }
//        return switch (month) {
//            case 1, 3, 5, 7, 8, 10, 12 -> 31;
//            case 2 -> isLeapYear(year) ? 29 : 28;
//            case 4, 6, 9, 11 -> 30;
//            default -> -1;
//        };
//    }
//    public static boolean isLeapYear(int year) {
//        if (year < 1 || year > 9999) {
//            return false;
//        }
//        if (year % 4 == 0) {
//            if (year % 100 != 0) {
//                return true;
//            } else {
//                if (year % 400 == 0) {
//                    return true;
//                } else {
//                    return false;
//                }
//            }
//        }
//        return false;
//    }



}
