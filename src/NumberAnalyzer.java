import java.util.Scanner;
public class NumberAnalyzer {
    public static void checkEvenOrOdd(int number){
        if(number % 2 == 0){
            System.out.println(number+" is an Even number");
        }else{
            System.out.println(number+" is an Odd number");
        }
    }

    public static void checkPrime(int num){
        boolean isPrime = true;
        if(num == 2){
            System.out.println(num+" is a Prime number");
        }else{
            for(int i = 2; i <= Math.sqrt(num); i++){
                if(num % i == 0){
                    isPrime = false;
                }
            }

            if(isPrime){
                System.out.println(num+" is a Prime number");
            }else{
                System.out.println(num+" is not a Prime number");
            }
        }
    }

    public static void factorial(int n){

        if(n < 0){
            System.out.println("Factorial not defined for negative numbers");
        }else{
            int fact = 1;
            for(int i = 1; i <= n; i++){
                fact *= i;
            }

            System.out.println("Factorial of "+n+" is "+ fact);
        }
    }

    public static void fibonacciSeries(int n){
        int a = 0, b = 1;
        System.out.print("Fibonacci series : "+a+" "+b+" ");

        for(int i = 2; i < n; i++){
            int c = a+b;
            System.out.print(c +" ");
            a = b;
            b = c;
        }
    }

    public static void sumOfDigit(int n){
        int sum = 0;
        while(n > 0){
            int last = n % 10;
            sum += last;
            n /= 10;
        }
        System.out.println("Sum is: "+sum);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----- Number Analyzer -----");
        System.out.print("1. Check Even or Odd\n2. Check Prime\n3. Find Factorial\n" +
                "4. Fibonacci Series\n5. Sum of Digits\n6. Exit\n");

        System.out.println();
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.println();
        switch(choice){
            case 1:
                System.out.println("You selected Even or Odd");
                System.out.print("Enter your number: ");
                int num = sc.nextInt();
                checkEvenOrOdd(num);
                break;

            case 2:
                System.out.println("You selected Prime");
                System.out.print("Enter the number: ");
                int num1 = sc.nextInt();
                checkPrime(num1);
                break;

            case 3:
                System.out.println("You selected Factorial");
                System.out.print("Enter the number: ");
                int num2 = sc.nextInt();
                factorial(num2);
                break;

            case 4:
                System.out.println("You selected Fibonacci Series");
                System.out.print("Enter the number: ");
                int num3 = sc.nextInt();
                fibonacciSeries(num3);
                break;

            case 5:
                System.out.println("You selected Sum of Digit");
                System.out.print("Enter the digits: ");
                int num4 = sc.nextInt();
                sumOfDigit(num4);
                break;

            case 6:
                System.out.println("Exiting program.....");
                break;

            default :
                System.out.println("invalid choice");
        }
    }
}
