//       * 
//     * * * 
//   * * * * *
// * * * * * * *
// * * * * * * *
//   * * * * *
//    * * * * 
//     * * *
//       *

import java.util.Scanner;
public class patterns_09 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows and cloumns");
        int n= sc.nextInt();
// upper traingle
        for(int i=0;i<n;i++){
            for(int j=1;j<n-i;j++){
                System.out.print("   ");
            }
            for(int j=1;j<=2*i+1;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
// lower traingle
        for(int i=n;i>0;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print("   ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
