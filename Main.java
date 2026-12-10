//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);

    System.out.println("\nPlease Enter your choice for calculate Area and Circumference: " +
            "\n1-Triangle." +
            "\n2-Rectangle." +
            "\n3-Circle." +
            "\nIf you went exit enter -1. ");

    int choice = input.nextInt();
    while (choice != -1) {

        try {

            switch (choice) {

                case 1:
                    System.out.println("\n--------------------------------------------------------------\n");

                    Triangle triangle = new Triangle();
                    System.out.println(triangle.nameShape());
                    System.out.print("\nPlease enter the height triangle: ");
                    triangle.setHeight(input.nextDouble());
                    System.out.print("\nPlease enter the base triangle: ");
                    triangle.setBase(input.nextDouble());
                    System.out.println("\nArea of triangle: " + triangle.calculateArea());
                    System.out.println("\nCircumference of triangle: " + triangle.calculateCircumference());

                    System.out.println("\n-----------------------------\n");

                    Triangle triangle1 = new Triangle();
                    System.out.print("\nPlease enter the height triangle: ");
                    triangle1.setHeight(input.nextDouble());
                    System.out.print("\nPlease enter the base triangle: ");
                    triangle1.setBase(input.nextDouble());
                    System.out.println("\nArea of triangle: " + triangle1.calculateArea());
                    System.out.println("\nCircumference of triangle: " + triangle1.calculateCircumference());

                    System.out.println("\n-----------------------------\n");

                    Triangle triangle2 = new Triangle();
                    System.out.print("\nPlease enter the height triangle: ");
                    triangle2.setHeight(input.nextDouble());
                    System.out.print("\nPlease enter the base triangle: ");
                    triangle2.setBase(input.nextDouble());
                    System.out.println("\nArea of triangle: " + triangle2.calculateArea());
                    System.out.println("\nCircumference of triangle: " + triangle2.calculateCircumference());

                    System.out.println("\n--------------------------------------------------------------\n");

                    break;

                case 2:
                    System.out.println("\n--------------------------------------------------------------\n");

                    Rectangle rectangle = new Rectangle();
                    System.out.println(rectangle.nameShape());
                    System.out.print("\nPlease enter the height rectangle: ");
                    rectangle.setHeight(input.nextDouble());
                    System.out.print("\nPlease enter the width rectangle: ");
                    rectangle.setWidth(input.nextDouble());
                    System.out.println("\nArea of rectangle: " + rectangle.calculateArea());
                    System.out.println("\nCircumference of rectangle: " + rectangle.calculateCircumference());

                    System.out.println("\n-----------------------------\n");

                    Rectangle rectangle1 = new Rectangle();
                    System.out.print("\nPlease enter the height rectangle: ");
                    rectangle1.setHeight(input.nextDouble());
                    System.out.print("\nPlease enter the width rectangle: ");
                    rectangle1.setWidth(input.nextDouble());
                    System.out.println("\nArea of rectangle: " + rectangle1.calculateArea());
                    System.out.println("\nCircumference of rectangle: " + rectangle1.calculateCircumference());

                    System.out.println("\n-----------------------------\n");

                    Rectangle rectangle2 = new Rectangle();
                    System.out.print("\nPlease enter the height rectangle: ");
                    rectangle2.setHeight(input.nextDouble());
                    System.out.print("\nPlease enter the width rectangle: ");
                    rectangle2.setWidth(input.nextDouble());
                    System.out.println("\nArea of rectangle: " + rectangle2.calculateArea());
                    System.out.println("\nCircumference of rectangle: " + rectangle2.calculateCircumference());

                    System.out.println("\n--------------------------------------------------------------\n");

                    break;

                case 3:

                    System.out.println("\n--------------------------------------------------------------\n");

                    Circle circle = new Circle();
                    System.out.println(circle.nameShape());
                    System.out.print("\nPlease enter the radius circle: ");
                    circle.setRadius(input.nextDouble());
                    System.out.println("\nArea of circle: " + circle.calculateArea());
                    System.out.println("\nCircumference of circle: " + circle.calculateCircumference());

                    System.out.println("\n-----------------------------\n");

                    Circle circle1 = new Circle();
                    System.out.print("\nPlease enter the radius circle: ");
                    circle1.setRadius(input.nextDouble());
                    System.out.println("\nArea of circle: " + circle1.calculateArea());
                    System.out.println("\nCircumference of circle: " + circle1.calculateCircumference());

                    System.out.println("\n-----------------------------\n");

                    Circle circle2 = new Circle();
                    System.out.print("\nPlease enter the radius circle: ");
                    circle2.setRadius(input.nextDouble());
                    System.out.println("\nArea of circle: " + circle2.calculateArea());
                    System.out.println("\nCircumference of circle: " + circle2.calculateCircumference());

                    System.out.println("\n--------------------------------------------------------------\n");

                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }

            System.out.println("\nPlease Enter your choice for calculate Area and Circumference: " +
                    "\n1-Triangle." +
                    "\n2-Rectangle." +
                    "\n3-Circle." +
                    "\nIf you went exit enter -1. ");

            choice = input.nextInt();

        } catch (InputMismatchException e) {
            System.out.println("Error, please enter number.");
        }
    }

}
