//Write a program to print the main diagonal elements of a square 2-D array.
package basics;

import java.util.*;
public class DiagonalElement{
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i][i] + " ");
        }
    }
}


