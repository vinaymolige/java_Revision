public class UsingCustomException extends CustimExceptions
{
public static void main (String argsp[]){
    int age =16;
    try{
        if (age <18){
            throw new CustimExceptions();
        }else{
            System.out.println("welcome to vote");
        }
    }catch (CustimExceptions e){
        System.out.println(e.ageExveption());
    }
}}
