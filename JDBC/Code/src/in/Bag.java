
package in;

import in.Ball.Basketball;
import in.Ball.Tennis;

public class Bag {
	Ball ref;
	{
		if(isBagEmpty()) {
			
			this.ref=ref;
			System.out.println("Ball added to a bag");
			
		}
		else {
			System.out.println("Bag is already contains Ball");
		}
	}
	
public void removeBall()
{
	if(isBagEmpty()) {
		System.out.println("Bag does not contain a BALL");
			System.out.println("\n");
		}
	
	else {
		ref=null;
		System.out.println("Ball removed");
		System.out.println("\n");
	}
}

public void addTennisBall() {
	System.out.println("Tennis ball is added");
	System.out.println("\n");
	
}

public void addBasketBall() {
	System.out.println("Basketball is added");
	System.out.println("\n");
	
}


boolean isBagEmpty() {
	// TODO Auto-generated method stub
	return ref==null? true:false;
}
public void showGame() {
	if(isBagEmpty()) {
		System.out.println("No ball  is present inside the bag");
		
	}
	else {
		
		if (ref instanceof Basketball) {
			
			Basketball bb=(Basketball)ref;
			System.out.println("Game is :" +bb);
			
		}
		else if(ref instanceof Tennis) {
			Tennis t=(Tennis)ref;
			System.out.println("Game is :" +t);
		}
	}
}
}


