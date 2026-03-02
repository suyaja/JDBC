package polymorphism;

public class VariableShadowing {
	
		static int a=10;
		int b=20;
	}
	class B extends VariableShadowing {
		static int a=50;
		int b=70; //non static
	
	public static void main(String[] args) {
		System.out.println(a);
		
		VariableShadowing s=new B();
		System.out.println(s.b);
		
		B v= (B) s;
		//System.out.println(b); in Static method we cannot access a non static members if you want to access by using object reference
		
		System.out.println(v.b); 
		
		
	}

}

