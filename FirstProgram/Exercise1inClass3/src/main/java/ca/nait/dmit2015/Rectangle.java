package ca.nait.dmit2015;

/**
 * asdasd
 * as
 * da
 * sd
 * asd
 * as
 * d
 * asd
 * 
 */

public class Rectangle {
    private  final double height;
    private  final double width;

    public Rectangle(double height, double width) {


        this.height = height;
        this.width = width;

    }
    public double getHeight() {
        return height;
    }
    public double getWidth() {
        return width;
    }
    public double getArea() {
        return width * height;
    }
    public double getPerimeter() {
        return  2 * (width + height);
    }


}