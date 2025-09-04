import java.util.Scanner;
class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to reverse: ");
        int no = sc.nextInt();
        int original = no;
        int rev = 0;

        while(no > 0){
            int lastDigit = no % 10;   
            rev = rev * 10 + lastDigit; 
            no = no / 10;             
        }
        
        System.out.println("Original Number: " + original);
        System.out.println("Reversed Number: " + rev);
        sc.close();
    }
}
