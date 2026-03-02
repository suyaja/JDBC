package in;

import java.util.Iterator;

public class coding {

	public static void main(String[] args) {
		int [] a= {5,2,6,1};
		
		
		for (int i = 0; i < a.length; i++) {
			int count=0;
			for (int j = i+1; j < a.length; j++) {
				
				if (a[i]>a[j]) {
					count ++;
					
				}
		
			}
			System.out.print(count);
		}
		}
	}

