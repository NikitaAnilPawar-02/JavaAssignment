import java.util.Scanner;

class SumNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of N: ");
        int no = sc.nextInt();
        int sum = 0;

        for(int i = 1; i <= no; i++){
            sum += i;
        }

        System.out.println("Sum of first " + no + " natural numbers: " + sum);
        sc.close();
    }
}
