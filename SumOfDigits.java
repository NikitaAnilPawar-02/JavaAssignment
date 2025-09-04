import java.util.Scanner;

class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find sum of digits: ");
        int no = sc.nextInt();
        int sum = 0;

        while(no > 0){
            int lastDigit = no % 10;  
            sum += lastDigit;       
            no = no / 10;         
        }

        System.out.println("Sum of digits: " + sum);
        sc.close();
    }
}
