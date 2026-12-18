//     * * * * * 
//     * * * * * 
//     * * * * * 
//     * * * * * 
//     * * * * * 

import java.util.Scanner;
public class patterns_01 {
    static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows and cloumns:");
        int r=sc.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=r;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
