// src/practiceFrombegeining/PrimeNumbers.java
            package practiceFrombegeining;

            public class PrimeNumbers {
                public static void main(String[] args) {
                    int n = 100;
                    for (int i = 2; i <= n; i++) {
                        if (isPrime(i)) {
                            System.out.println(i + " is prime");
                        }
                    }
                }

                static boolean isPrime(int num) {
                    if (num < 2) return false;
                    if (num == 2) return true;
                    if (num % 2 == 0) return false;
                    int limit = (int) Math.sqrt(num);
                    for (int i = 3; i <= limit; i += 2) {
                        if (num % i == 0) return false;
                    }
                    return true;
                }
            }