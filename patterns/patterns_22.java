// 5 5 5 5 5 5 5 5 5 
// 5 4 4 4 4 4 4 4 5 
// 5 4 3 3 3 3 3 4 5 
// 5 4 3 2 2 2 3 4 5 
// 5 4 3 2 1 2 3 4 5 
// 5 4 3 2 2 2 3 4 5 
// 5 4 3 3 3 3 3 4 5 
// 5 4 4 4 4 4 4 4 5 
// 5 5 5 5 5 5 5 5 5

// java.util.Scanner;
public class patterns_22 {
    static void main(String[]args){
        // Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows and cloumns");
        // int rows=sc.nextInt();
        // int col=sc.nextInt();
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}