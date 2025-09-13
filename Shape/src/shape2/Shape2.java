/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shape2;

/**
 *
 * @author Dell
 */
public class Shape2 {
    
    /**
     * @param args the command line arguments
    */
    
    public static void main(String[] args) {
         // Test superclass Shape
        Shape s1 = new Shape();
        System.out.println(s1.toString()); 
        s1.setColor("blue");
        s1.setFilled(false);
        System.out.println("Color: " + s1.getColor());
        System.out.println("Filled: " + s1.isFilled());

        System.out.println("------");

        // Test subclass Circle
        Circle c1 = new Circle();
        System.out.println(c1.toString()); // default radius=1.0
        Circle c2 = new Circle(2.5, "red", true);
        System.out.println(c2.toString());
        System.out.println("Area: " + c2.getArea());
        System.out.println("Perimeter: " + c2.getPerimeter());

        System.out.println("------");

        // Test subclass Rectangle
        Rectangle r1 = new Rectangle();
        System.out.println(r1.toString()); // default width=1.0, length=1.0
        Rectangle r2 = new Rectangle(2.0, 4.0, "yellow", true);
        System.out.println(r2.toString());
        System.out.println("Area: " + r2.getArea());
        System.out.println("Perimeter: " + r2.getPerimeter());

        System.out.println("------");

        // Test subclass Square
        Square sq1 = new Square();
        System.out.println(sq1.toString());
        Square sq2 = new Square(5.0, "purple", false);
        System.out.println(sq2.toString());
        System.out.println("Side: " + sq2.getSide());
        sq2.setSide(7.0);
        System.out.println("After setSide(7.0): " + sq2.toString());
        System.out.println("Area: " + sq2.getArea());
        System.out.println("Perimeter: " + sq2.getPerimeter());
    }
    
}
