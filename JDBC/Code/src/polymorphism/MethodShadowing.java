package polymorphism;

public class MethodShadowing {
	public static void main() {
		System.out.println("tamil");
	}
	
	class B extends MethodShadowing{
		public static void main() {
			System.out.println("english");
		}
		 public static void main(String[] args) {
			   main();
			
			   
			   
	}
   
   }

}

