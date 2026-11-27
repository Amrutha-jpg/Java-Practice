public class PrimeNumbers {
    public static void main(String[] args) {
        System.out.println("Printing prime numbers from 1 to 100");

        for (int number = 2; number <= 100; number++) {
            boolean isPrime = true;

            for (int divisor = 2; divisor * divisor <= number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(number);
            }
        }
    }
}
