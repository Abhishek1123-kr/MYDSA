//   * * * * * * *
//     * * * * *
//       * * * 
//         *

import java.util.Scanner;
public class patterns_08 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=0;j<n-i;j++){
                System.out.print("   ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
