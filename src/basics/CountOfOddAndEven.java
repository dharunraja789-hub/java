package basics;

	import java.util.*;
	public class CountOfOddAndEven {

	    public static void main(String[] args){
	        Scanner x = new Scanner(System.in);
	       
	        int A = x.nextInt();
	        int B = x.nextInt();
	       
	        int[][] mat = new int[A][B];
	       
	       
	        int evc = 0;
	        int odc = 0;
	       
	        for(int i=0 ; i<A ; i++){
	            for(int j=0 ; j<B ; j++){
	                mat[i][j] = x.nextInt();
	               
	                if(mat[i][j] % 2 == 0 ){
	                    evc++;
	                }
	                if(mat[i][j] % 2 != 0){
	                    odc++;
	                }
	            }
	        }
	       
	        System.out.println("Even: "+evc);
	        System.out.println("Odd: "+odc);
	       
	       
	       
	    }
	}

