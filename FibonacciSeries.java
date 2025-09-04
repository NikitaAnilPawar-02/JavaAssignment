import java.util.Scanner;

class FibonacciSeries{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many upto series do you want?: ");
        int no = sc.nextInt();
        int no1 = 0, no2 = 1, no3; 
        if(no >= 1){
            System.out.print(no1+" ");
        }if(no >= 2){
            System.out.print(no2+" ");
        }
        for(int i= 3; i <= no; i++){
            no3 = no1 + no2;
            System.out.print(no3+" ");
            no1 = no2; 
            no2 = no3;
        }
        sc.close();
    }
}