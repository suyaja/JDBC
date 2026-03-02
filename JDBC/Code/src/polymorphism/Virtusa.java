package polymorphism;
import java.util.*;
public class Virtusa {
	
	public static void missingEven(int [] a) {
		boolean missing=false;
		
		
		for (int i = 0; i < a.length-1; i++) {
			
				if(a[i]+2!=a[i+1]) {
					System.out.println("missing even number is :" + (a[i]+2));
					break;
				}
				
				
				else {
				 if(!missing) {
						System.out.println("next even number of array is :"+(a[a.length-1]+2));
						break;
				 }
						
					
				}
		}
				
				
					}
		
	
	
public static void main(String[] args) {
	
	
	int []a= {2,4,8,10,12};
	
	
	missingEven(a);
	
}
}
