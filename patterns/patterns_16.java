// A
// B B
// C C C
// D D D D
// E E E E E

import java.util.*;
public class patterns_16 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows and cloumns");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)(i+64)+ " ");
            }
            System.out.println();
        }
    }
}