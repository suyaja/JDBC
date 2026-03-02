package string;
import java.util.*;
public class Palindrome {
	
	static Scanner sc=new Scanner(System.in);
	public static String reverse(String s) {
		String rev="";
		for (int i = 0; i < s.length(); i++) {
			
			char ch=s.charAt(i);
			rev=ch+rev;
		}
		return rev;
	}
	
	public static boolean isPalindrome(String s) {
		
		String rev=reverse(s);
		System.out.println("Reverse :"+ rev);
		
		if(s.equalsIgnoreCase(rev))
		return true;
		else 
			return false;
		
	}
	public static void main(String[] args) {
		System.out.println("Enter String :");
		String str=sc.nextLine();
		
		if(isPalindrome(str)) {
			System.out.println("Palindrome String " );
		}
		else
			System.out.println("Not Palindrome String ");
	}

}
