
package in;

import java.util.*;

import in.Ball.Basketball;
import in.Ball.Tennis;

public class UserInterface {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		
		Bag ref=new Bag();
		 boolean menu=true;
		 do {
			 
			 System.out.println("1. for adding a ball\n2.for removing ball\n3.for checking bag is empty or not\n4.finnd the game\n5.exit");
			 int choice =sc.nextInt();
			 switch (choice) {
			case 1: 
				System.out.println("press a for Basketball\n press b for tennis ");
				char input=sc.next().charAt(0);
				
				switch (input) {
				case 'a':ref.addBasketBall();
				break;
				
				case 'b':  ref.addBasketBall();
				break;
				
				default:
					System.out.println("Unexpected value");
				}
		
				
			case 2:	ref.removeBall();
			break;
			
			case 3:	System.out.println(ref.isBagEmpty()?"Bag is empty":"Bag is not empty");
			break;
			
			case 4:ref.showGame();
			break;
			
			case 5:menu=false;
			System.out.println("exit");
			break;
			
			default:
				System.out.println("Invalid Input");
			}
			
		} while (menu);
		
	}
	

}
