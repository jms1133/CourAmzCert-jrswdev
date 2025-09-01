package Labs.lab06classyShapes;
// This class will contain methods for calculating shape properties like area and perimeter

public class ShapeMetricCalculator {

    public static  double calculateRectangleArea(Rectangle rectangle){
        return rectangle.length * rectangle.width;
    }

    public static double calculateCircleArea(Circle circle){
        return Math.PI * circle.radius * circle.radius;
    }

}
