package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("Test circle: ");
        Circle cr = new Circle();
        System.out.println(cr);

        cr = new Circle(1.23);
        System.out.println(cr);

        System.out.println("Test cylinder: ");
        Cylinder cy = new Cylinder();
        System.out.println(cy);

        cy = new Cylinder(2.34);
        System.out.println(cy);

        cy = new Cylinder(2.34, 3.45);
        System.out.println(cy);

    }
}
