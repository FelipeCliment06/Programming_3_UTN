package EJ_2;

public class Original {

    ///El código proporcionado viola el principio abierto/cerrado (OCP - Open/Closed Principle)
    ///del conjunto de principios SOLID. Este principio establece que las clases deben estar abiertas
    ///para la extensión pero cerradas para la modificación

    /* class Circle {
    double radius;
        public Circle(double radius) { this.radius = radius; }
        }


    class Square {
        double side;
            public Square(double side) { this.side = side; }
    }

    class AreaCalculator {
        public double calculate(Object shape) {
            if (shape instanceof Circle) {
                return Math.PI * ((Circle) shape).radius * ((Circle) shape).radius;
            } else if (shape instanceof Square) {
                return ((Square) shape).side * ((Square) shape).side;
            }
        return 0;
        }
    }
*/
}
