import java.util.ArrayList;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        int i=0;
        Scanner scanner=new Scanner(System.in);

        int opcion = 0;
        ArrayList<String> list=new ArrayList<>();

        list.add("hola");
        list.add("juan");
        list.add("gorrudo");
        list.add("lauta vende paty");

        do {
            System.out.println("ingrese el num del ejerciocio");
            opcion= scanner.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("ingrese un num: ");
                    i=scanner.nextInt();
                    Function<Integer,Integer>duplicar= x->x*2;
                    System.out.println("num duplicado: "+duplicar.apply(i));
                    break;
                case 2:
                    System.out.println("ingrese un num: ");
                    i=scanner.nextInt();
                    Predicate<Integer> verificar= x-> x%2==0;
                    System.out.println("el num es par? "+verificar.test(i));
                    break;
                case 3:
                    String msj="Q onda ma?";
                    Consumer<String> ImprimirMsj= mensaje-> System.out.println(mensaje);
                    ImprimirMsj.accept(msj);
                    break;
                case 4:
                    String msj1="Q onda ma?";
                    Consumer<String>reescribirMsj= System.out::println;
                    reescribirMsj.accept(msj1+" (con referencia)");
                    break;
                case 5:
                    System.out.println("ingrese un num: ");
                    i=scanner.nextInt();
                    Function<Integer,Integer> AlCuadrado= Main::cuadrado;
                    System.out.println(AlCuadrado.apply(i));
                    break;
                case 6:
                    list.stream()
                            .map(String::toUpperCase)
                            .forEach(System.out::println);
                    break;
                case 7:
                    list.stream()
                            .filter(p -> p.length()>4)
                            .forEach(System.out::println);
                    break;
                case 8:

                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    break;

            }

        }while (opcion!=0);






















    }
    public static int cuadrado(int num){

        return num*num;
    }
}