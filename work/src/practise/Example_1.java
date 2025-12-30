package practise;

class A {
	void method_A() {
		System.out.println("A is Class");
	}
	
	A(){
		System.out.println("Non Parameterised constructor");
	}
	A(int a){
		System.out.println(10210);
	}
}

public class Example_1 {
	
	public static void main(String[] args) {
		
		
		A a = new A();
		a.method_A();
		
	}

}
