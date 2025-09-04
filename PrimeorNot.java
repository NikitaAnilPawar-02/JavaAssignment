import java.util.Scanner;

class PrimeorNot{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to check whether a number is prime or not?: ");
        int no = sc.nextInt();
        boolean isPrime = true;

        if(no<=1){
            isPrime = false;
        }else{
            for(int i = 2; i <= Math.sqrt(no); i++){
                if(no % i == 0){
                    isPrime = false;
                    break;
                }
            }
        }

        if(isPrime){
            System.out.println(no+" is Prime Number");
        }else{
            System.out.println(no+" is Not a Prime Number");
        }
        sc.close();
    }
    
}