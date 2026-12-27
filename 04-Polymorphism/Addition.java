//Compile-time polymorphism (Method Overloading)

public class Addition {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(double a, double b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        Addition obj = new Addition();

        obj.add(10, 20);
        obj.add(5.5, 2.5);
    }
}
