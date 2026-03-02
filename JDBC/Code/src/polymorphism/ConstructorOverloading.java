package polymorphism;

public class ConstructorOverloading {
	 ConstructorOverloading(){
		 System.out.println("no formal arguments");
		 
	 }
	 
     ConstructorOverloading(String b){
    	 System.out.println("datatype formal arguments");
		 
	 }
     ConstructorOverloading(boolean b,char c){
    	 System.out.println("order of arguments");
	 
    }
     public static void main(String[] args) {
    	 ConstructorOverloading v=new ConstructorOverloading();
    	 ConstructorOverloading s=new ConstructorOverloading("vijay");
    	 ConstructorOverloading k=new ConstructorOverloading(true,'v');
    	 ConstructorOverloading n=new ConstructorOverloading(true,'v');
    	 
     }

}
