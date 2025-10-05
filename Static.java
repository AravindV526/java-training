public class Static {
    static int x;
    static {
        System.out.println("Value of x : " + x);
    }
    void show() {
        System.out.println("From show");
    }
    public static void main(String[] args) {
        new Static().show();
    }
	static{
System.out.println("last static block");
}
}