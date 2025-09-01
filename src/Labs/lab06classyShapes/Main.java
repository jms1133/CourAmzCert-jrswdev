package Labs.lab06classyShapes;

public class Main {
    public static void main(String[] args) {
       Rectangle rectangle = new Rectangle(5, 3);
       Circle circle = new Circle(5);

       double rectangleArea = ShapeMetricCalculator.calculateRectangleArea(rectangle);
       double circleArea = ShapeMetricCalculator.calculateCircleArea(circle);

       System.out.printf("The area of the rectangle is: %.2f.\n", rectangleArea);
       System.out.printf("The area of the circle is: %.2f.\n", circleArea);
    }
}
