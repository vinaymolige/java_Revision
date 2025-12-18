package practiceFrombegeining;

public class LargestAmongTheThreeNumbers {
    public static void main() {
        int a , b , c ;
        a = 1 ;
        b = 2 ;
        c = 3 ;

        if(a>b && a<c){
            System.out.print(a);
        }
        else if (b>a&&b>c){
            System.out.print(b);
        }
        else {
            System.out.print(c);
        }

    }
}
