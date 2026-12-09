class Shape {
    private double radius, height, side;

    // Setters (Encapsulation)
    public void setCube(double side) { this.side = side; }
    public void setSphere(double radius) { this.radius = radius; }
    public void setCylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Volume calculations
    public double getCubeVolume() { return side * side * side; }
    public double getSphereVolume() { return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3); }
    public double getCylinderVolume() { return Math.PI * radius * radius * height; }
}

public class acp {
    public static void main(String[] args) {
        Shape s = new Shape();

        s.setCube(3);
        System.out.println("Cube Volume: " + s.getCubeVolume());

        s.setSphere(2.5);
        System.out.printf("Sphere Volume: %.2f%n", s.getSphereVolume());

        s.setCylinder(2, 5);
        System.out.printf("Cylinder Volume: %.2f%n", s.getCylinderVolume());
    }
}
