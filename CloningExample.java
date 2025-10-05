class Employee implements Cloneable {
    private String name;
    private int age;
    private double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', age=" + age + ", salary=" + salary + "}";
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

public class CloningExample {
    public static void main(String[] args) {
        try {
            Employee original = new Employee("John", 30, 50000);
            Employee clone = (Employee) original.clone();

            System.out.println("Original: " + original);
            System.out.println("Clone: " + clone);

            original.setName("Jane");
            original.setAge(35);
            original.setSalary(60000);

            System.out.println("\nAfter modifying original:");
            System.out.println("Original: " + original);
            System.out.println("Clone: " + clone);

        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}