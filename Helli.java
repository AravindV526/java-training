public class Helli {
    public static void main(String[] args) {
        Box b1 = new Box(10, 5, 3);
        Box b2 = new Box(7.5, 4.2, 6);
        System.out.println("Volume of Box 1: " + b1.volume());
        System.out.println("Volume of Box 2: " + b2.volume());
    }
}
class Box {
    double length;
    double breadth;
    double height;
    Box(double l, double b, double h) {
        length = l;
        breadth = b;
        height = h;
    }
    double volume() {
        return length * breadth * height;
    }
}
