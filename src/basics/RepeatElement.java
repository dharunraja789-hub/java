//Write a program to count how many times a given number x appears in a 2-D array.



package basics;

import java.util.*;

public class RepeatElement {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       int rows = sc.nextInt();
       int cols = sc.nextInt();

       int[][] arr = new int[rows][cols];

       for (int i = 0; i < rows; i++) {
           for (int j = 0; j < cols; j++) {
               arr[i][j] = sc.nextInt();
           }
       }

       int x = sc.nextInt();

       int count = 0;

       for (int i = 0; i < rows; i++) {
           for (int j = 0; j < cols; j++) {
               if (arr[i][j] == x) {
                   count++;
               }
           }
       }

       System.out.println(count);
   }
}

