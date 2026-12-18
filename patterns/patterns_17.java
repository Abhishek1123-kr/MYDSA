//     A
//    ABA
//   ABCBA
//  ABCDCBA
// ABCDEDCBA

import java.util.Scanner;
public class patterns_17 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows and cloumns");
        int n=sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=i;j>=1;j--){
                System.out.print(" ");
            }
            for (int j=1;j<=n-i+1;j++){
                System.out.print((char)(j+64));
            }
            for(int j=1;j<=n-i;j++){
                System.out.print((char)(n-i-j+65));
            }
            System.out.println();
        }
    }
}