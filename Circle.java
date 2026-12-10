public class Circle extends Shape implements NameShape {
    private double radius;

    public Circle() {

    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Error number, Please enter a positive number.");
        }
    }

    @Override
    public double calculateArea() {
        return 3.142 * radius * radius;
    }

    @Override
    public double calculateCircumference() {
        return 2 * 3.142 * radius;
    }

    @Override
    public String nameShape() {
        return "** Circle **";
    }
}
