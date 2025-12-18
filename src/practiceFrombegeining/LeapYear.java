package practiceFrombegeining;

public class LeapYear {
    static void main() {
        int year = 2001;
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0){
        System.out.println("its a leap yeay");
    }
        else {
            System.out.println("its not a leap yeay");
        }
}}
