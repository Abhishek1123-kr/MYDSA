// E 
// D E 
// C D E 
// B C D E 
// A B C D E


import  java.util.Scanner;
public class patterns_18 {
    static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        
        for (int i = 1; i <= n; i++) {
    char start = (char) ('A' + n - i);
    for (char ch = start; ch <= 'E'; ch++) {
        System.out.print(ch + " ");
    }
    System.out.println();
}
    }
}