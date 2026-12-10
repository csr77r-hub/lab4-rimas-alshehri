public class Triangle extends Shape implements NameShape {
    private double height;
    private double base;

    public Triangle() {

    }

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Error number, Please enter a positive number.");
        }
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if (base > 0) {
            this.base = base;
        } else {
            System.out.println("Error number, Please enter a positive number.");
        }
    }

    @Override
    public double calculateArea() {
        return (height * base) / 2;
    }

    @Override
    public double calculateCircumference() {
        return base + base + base;
    }

    @Override
    public String nameShape() {
        return "** Triangle **";
    }
}
