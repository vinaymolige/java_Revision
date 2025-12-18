package practiceFrombegeining;

public class Factorial {
    static void main() {
        int n = 5;
        int sum = 1;
        for (int i = n ; i >=1; i--){
            sum=sum*i;
        }
        System.out.print(sum);
    }
}
