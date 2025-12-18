package practiceFrombegeining;

public class fivinaciSeries {
    static void main() {
        int a= 0;
        int b =1;
        int next= 0;
        int f = 10;
        int i = 0;
        while (f!=i){
            next = a+b;
            a=b;
            b=next;
            i++;
            System.out.println(next);
        }
    }
}
