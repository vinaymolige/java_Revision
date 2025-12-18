package practiceFrombegeining;

public class FindingOddNumber {
    static void main() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i + " is an odd number.");
            }
            else {
                System.out.println(i + " is even number.");
            }
        }
    }
}
