public class FinalFinallyBlockExample {
    public static void main(String[] args) {

        final int a = 10;
        String s = "Hello, World!";
        System.out.println("Value of final variable a = " + a);

        try {
            s= "New Value";
            System.out.println("Inside try block" + s);
            int result = 10 / 0; // This will cause ArithmeticException
        }
        catch(Exception e) {
            System.out.println("Exception caught: " + e);
        }
        finally {
            System.out.println("This is the finally block. It always runs.");
        }
    }
}
