package in;

import java.util.*;

public class Binary {
	
	
	public static int isCons(int number,String binary) {
		
		int [] arr=new int[binary.length()];
		
		for(int i=0;i<binary.length(); i++) {
			
			if(binary.charAt(i)==1 && binary.charAt(i+1)==1) {
			
			return 1;
		}
		}
			return 0;
	
	
		
	}
	
	
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.println("Enter number");
		int number=sc.nextInt();
		
		String binary=Integer.toBinaryString(number);
		System.out.println(binary);
		 isCons(number, binary);
		 
		 int result = isCons(number, binary);
	        System.out.println("Output: " + result);

		}
		
	}


