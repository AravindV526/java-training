package Pack2;
interface MyInterface{
	double PI=3.14;
	default void show() {
		System.out.println();
		
	}
	public void print();
}
public class InteraceDemo implements MyInterface{
	public void print() {
		
	}

	public static void main(String[] args) {
		MyInterface MyInterfaceObject =new  InteraceDemo();
		MyInterfaceObject.print();

	}

}