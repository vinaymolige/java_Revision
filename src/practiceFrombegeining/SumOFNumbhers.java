package practiceFrombegeining;

public class SumOFNumbhers {
    static void main() {
  System.out.println(withFormula(10));
  System.out.println(withLoop(10 ));
    }
    static int withLoop(int number){
        int sum = 0;
        for (int i = 0 ; i <=number; i++){
            sum+=i;
        }
        return sum;
    }

    static int withFormula(int number ){
        int sum = number*(number+1)/2;
        return sum;
    }
}
