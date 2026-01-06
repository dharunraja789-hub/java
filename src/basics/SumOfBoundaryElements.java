package basics;

	import java.util.*;
	public class SumOfBoundaryElements {

	    public static void main(String[] args){
	        Scanner x = new Scanner(System.in);
	       
	        int a = x.nextInt();
	        int b = x.nextInt();
	       
	        int[][] bound = new int[a][b];
	        int sum = 0;
	       
	        for(int i=0 ; i<a ; i++){
	            for(int j=0 ; j<b ; j++){
	                bound[i][j] = x.nextInt();
	               
	                if(i == 0 || i == a-1 || j == 0 || j == b-1){
	                    sum += bound[i][j];
	                }
	            }
	        }
	        System.out.println(sum);
	       
	       
	    }
	}
	   
