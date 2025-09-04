import java.util.Scanner;

class Factorial{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to find factorial: ");
        int no = sc.nextInt();
        int fact = 1;

        for(int i = 1; i <= no; i++){
            fact *= i;
        }

        System.out.println("Factorial of a number: "+fact);
        sc.close();
    }
    
}