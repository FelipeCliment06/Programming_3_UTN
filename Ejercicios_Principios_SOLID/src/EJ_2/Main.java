package EJ_2;



public class Main {
    public static void main(String[] args) {

        calcularArea circulo=new Circulo(5);
        calcularArea cuadrado=new Cuadrado(3);

        System.out.println(circulo.toString());
        System.out.println(cuadrado.toString());


        double area=AreaCalculator.calcularArea(circulo);
        System.out.println(area);

        area=AreaCalculator.calcularArea(cuadrado);
        System.out.println(area);
    }
}
