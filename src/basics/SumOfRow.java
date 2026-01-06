package basics;
import java.util.*;
public class SumOfRow {
    public static void main(String[] args){
        Scanner m = new Scanner(System.in);
       
        int x = m.nextInt();
        int y = m.nextInt();
       
        int[][] mat = new int[x][y];
       
        for(int i=0 ; i<x ; i++){
            for(int j=0 ; j<y ; j++){
                mat[i][j] = m.nextInt();
            }
        }
       
        for(int i=0 ; i<x ; i++){
            int sum =0 ;
            for(int j=0 ; j<y ; j++){
                sum += mat[i][j];
            }
            System.out.println(sum);
        }
       
    }
}

