package basics;
import java.util.*;
public class ArrayElements {
	public static void main(String[] args) {
		System.out.println("Enter the numner of Arrays:");
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int arr[]=new int[n];
	System.out.print("Array Elements are:");
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
	}
	for(int i=0;i<arr.length;i++) {
		
	
	System.out.println(arr[i]);
	}
}
}