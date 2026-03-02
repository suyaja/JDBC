package in;
import java.util.*;
public class Largest {
	public static int solve(int [] a) {
		int max=a[0];
		for (int i = 1; i < a.length; i++) {
			if(a[i]>max)
				max=a[i];
			
		}
		return max;
		}
	public static void main(String[] args) {
		int a[]= {1,2,33,44,66,7,8,100,33,55,77,88};
		System.out.println(Arrays.toString(a));
		
		int result=solve(a);
		System.out.println("1st  largest number in array :" +result);
	}
}

