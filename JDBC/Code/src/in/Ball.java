package in;

public class Ball {
	
	String radius;
	Ball(String radius){
		this.radius=radius;
	}
	
	public String getRadius() {
		 return radius;
	}
	public void setRadius() {
		this.radius=radius;
	}
	
	@Override
	public String toString() {
		return "Ball with radius " + radius;
	
}
class Basketball extends Ball{
	
	String game="Basketball";

	Basketball(String radius) {
		super(radius);
		// TODO Auto-generated constructor stub
		
	
	}
	
}

class Tennis extends Ball{
	
	String game="Tennis";

	Tennis(String radius) {
		super(radius);
		// TODO Auto-generated constructor stub
		
		
	}
	
}
}

	
	
	
	
