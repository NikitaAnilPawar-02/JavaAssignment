import java.util.Scanner;
class PalindromeOrNot{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to check whether a number is Palindrome or not?: ");
        int no = sc.nextInt();
        int original = no;
        int rev = 0;

        while(no>0){
            int lastDigit = no % 10; 
            rev = rev * 10 + lastDigit;
            no = no / 10;
        }
        
        if(rev == original){
            System.out.print(original+ " is Palindrome");
        }else{
            System.out.print(original+ " is Not Palindrome");
        }
        sc.close();
    }
}