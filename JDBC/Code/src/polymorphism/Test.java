package polymorphism;

public class Test {
	//number of arguments
	
	public static void test() {
		System.out.println("zero formal arguments");
	}
	public static void test(int a) {
		System.out.println("one formal arguments");
	}
	public static void test(int a,int b) {
		System.out.println("two formal arguments");
	}
	
	//data types of arguments
	public static void test(String a,String b) {
		System.out.println("String formal arguments");
	}
	public static void test(boolean a,boolean b) {
		System.out.println("boolean formal arguments");
	}
	public static void test(char a,char b) {
		System.out.println("Character formal arguments");
	}
	
	// order of arguments
	public static void test(String a,boolean b,char c) {
		System.out.println("String boolean character order");
	}
	public static void test(char a,boolean b,String c) {
		System.out.println("character boolean String");
	}
	public static void test(String a,char b,boolean c) {
		System.out.println("String character boolean");
	}
	public static void main() {
		System.out.println("one ");
	}
	
	public static void main(String [] args) {
		
		// number of arguments
		main();
		test();
		test(10);
		test(10,20);
		System.out.println("\n");
		
		//Data Types of arguments
		test("hello","miss yu");
		test(true,false);
		test('v','s');
		System.out.println("\n");
		
		//Order of arguments
		test("Hello",true,'a');
		test('a',true,"miss you");
		test("miss yuu ",'a',true);
		System.out.println("\n");
		
		
		
	}
  
}
