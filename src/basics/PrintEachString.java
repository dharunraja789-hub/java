package basics;
import java.util.*;
public class PrintEachString {
public static void main(String[] args) {
	System.out.println("Enter the String:");
	Scanner sc=new Scanner(System.in);
	String str=sc.nextLine();
	String w="";
	str+=" ";
	System.out.println("the Changed String are:");
	for(int i=0;i<str.length();i++) {
	char ch=str.charAt(i);
	if(ch!=' ') {//to check and seperate the word by space
		
		
		w=w+ch;
	}else {
		//System.out.println(w);to print a word in new line
		//System.out.println(w.charAt(0));//to print First Letter in the String.
		
		//to print first two letter (w.substring(0,2);
		if(w.startsWith("R")) {//to print the word Starts with particular word
			System.out.println(w);
		}
		w="";
		
	}
	}
	
	}
	
	
}


































