package src;

public class Cylinder extends Circle {
    private double height = 1.0;

    Cylinder() {
    }

    Cylinder(double height) {
        this.height = height;
    }

    Cylinder(double height, double radius) {
        super(radius);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume() {
        return height * this.getRadius() * this.getRadius() * Math.PI;
    }

    @Override
    public String toString() {
        return "This is a cylinder with the height = " + this.getHeight() + " and radius = " + this.getRadius() + ", which is a subclass of " + super.toString();
    }
}
