package practiceFrombegeining;

public class REverseNumber {

    static void main() {
        int n = 121;
        int original= n ;
        int reversed= 0;
        int count = 0;
        while (n != 0){
            reversed = reversed * 10 + n % 10;
            n/=10;
            count++;
        }
        System.out.println(reversed);
        System.out.println(isPlandrome(original,reversed));
        System.out.print(count);
        
    }
    static  Boolean isPlandrome(int number, int reversed ){
        return number == reversed;
    }
        
}
