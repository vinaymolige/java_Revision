package practiceFrombegeining;

public class SumOfDifits
{
    static void main() {
        int n = 123;
        int sum=0;
        while (n!=0){
            sum=sum+n%10;
            n=n/10;
        }
        System.out.print(sum);
    }
}
