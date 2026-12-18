// **********
// ****  ****
// ***    ***
// **      **
// *        *
// *        *
// **      **
// ***    ***
// ****  ****
// **********

// java.util.Scanner;
public class patterns_19 {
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