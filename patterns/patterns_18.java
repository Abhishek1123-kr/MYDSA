// E 
// D E 
// C D E 
// B C D E 
// A B C D E


import  java.util.Scanner;
public class patterns_18 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of rows and cloumns:");
        int r=sc.nextInt();
        
        for(int i=1;i<=r;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)(j+64)+" ");
        }
            System.out.println();
        }
    }
}