package TUF.Math;

import java.util.Scanner;

public class LargestDigit {
    public static int largestDigit(int n) {
        int largestNum = 0;
        while(n>0) {
            int num = n%10;
            largestNum = Math.max(num, largestNum);
            n = n/10;
        }
        return largestNum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Largest digit: " + largestDigit(n));

        sc.close();
    }
}
