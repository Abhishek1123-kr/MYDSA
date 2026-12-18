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

import  java.util.Scanner;
public class patterns_19 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        // upper
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            for(int j=1;j<=n-i;j++){
                System.out.print("   ");
            }
            for(int j=n-i;j>=1;j--){
                System.out.print("   ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(" * ");
            }
            System.out.println();
        }
        // lower
            for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            for(int j=1;j<=n-i;j++){
                System.out.print("   ");
            }
            for(int j=n-i;j>=1;j--){
                System.out.print("   ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}