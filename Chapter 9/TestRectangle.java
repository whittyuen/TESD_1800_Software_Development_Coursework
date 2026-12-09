/*
Author: Whittaker Yuen
Date: 12/7/26

This program creates a rectangle class with two constructors, one with default values and one with specified values.
It also has methods to calculate the area and perimeter of the rectangle.
The main method creates two rectangles and prints their width, height, area, and perimeter.
*/

public class TestRectangle { 
    public static void main(String[] args) {
        // Create a rectangle with length 4 and height 40
        Rectangle rectangle1 = new Rectangle(4, 40);
        System.out.println("Rectangle 1:");
        System.out.println("Width: " + rectangle1.width + 
            "\nHeight: " + rectangle1.height + 
            "\nArea: " + rectangle1.getArea() + 
            "\nPerimeter: " + rectangle1.getPerimeter() +"\n");

        // Create a rectangle with length 3.5 and height 35.9
        Rectangle rectangle2 = new Rectangle(3.5, 35.9);
        System.out.println("Rectangle 2:");
        System.out.println("Width: " + rectangle2.width + 
            "\nHeight: " + rectangle2.height + 
            "\nArea: " + rectangle2.getArea() + 
            "\nPerimeter: " + rectangle2.getPerimeter() + "\n");
    }
}

// Define the rectangle class
class Rectangle {
    double width;
    double height;

// Create a constructor with default values
    Rectangle() {
        width = 1;
        height = 1;
    }

// Create a constructor with specified values
    Rectangle(double newWidth, double newHeight) {
        width = newWidth;
        height = newHeight;
    }

// Return the area of the rectangle
    double getArea() {
        return width * height;
    }

// Return the perimeter of the rectangle
    double getPerimeter() {
        return 2 * (width + height);
    }
}