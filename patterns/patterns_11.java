// 1 
// 0 1 
// 1 0 1 
// 0 1 0 1 
// 1 0 1 0 1

import java.util.Scanner;
public class patterns_11 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j) % 2 == 0 || j==i ){
                    System.out.print("1 ");
                }else { 
                    System.out.print("0 ");

                }
                // System.out.println();
            }
            System.out.println();
        }
    }
}