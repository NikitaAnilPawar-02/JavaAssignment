import java.util.*;
class StarPattern2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("How many rows do you want?: ");
        int row = sc.nextInt();

        for(int i = 1; i<=row; i++){
            for(int j = row; j >=i; j--){
                System.out.print("* ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}