// A B C D E
// A B C D
// A B C
// A B
// A

import java.util.*;
public class patterns_15 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows and cloumns");
        int n=sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}