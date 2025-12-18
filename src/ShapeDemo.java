// filepath: d:\Java_Revision\src\ShapeDemo.java
public class ShapeDemo {
    public static void main(String[] args) {
        // Using Shape references to demonstrate abstraction and polymorphism
        Shape s1 = new Circle();
        Shape s2 = new Rectangle();

        s1.draw(); // Drawing a circle
        s2.draw(); // Drawing a rectangle

        // Demonstrate with an array of Shape
        Shape[] shapes = { new Circle(), new Rectangle(), new Circle() };
        for (Shape s : shapes) {
            s.draw();

        }
    }
}
