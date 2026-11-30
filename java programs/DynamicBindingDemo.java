class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing rectangle");
    }
}

class Triangle extends Shape {
    void draw() {
        System.out.println("Drawing triangle");
    }
}

public class DynamicBindingDemo {
    public static void main(String[] args) 
    {

        Shape shape1 = new Circle();
        Shape shape2 = new Rectangle();
        Shape shape3 = new Triangle();
        
        shape1.draw(); // Calls Circle's draw
        shape2.draw(); // Calls Rectangle's draw
        shape3.draw(); // Calls Triangle's draw
        
         Shape[] shapes = {new Circle(), new Rectangle(), new Triangle()};
        for (Shape s : shapes) {
            s.draw(); // Dynamic binding at runtime
        }
    }
}