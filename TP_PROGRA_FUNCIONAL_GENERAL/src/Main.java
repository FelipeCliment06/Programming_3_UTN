import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        int opcion=0;
        int count=0;
        Scanner scanner=new Scanner(System.in);

        ArrayList<Integer>listanum=new ArrayList<>();
        listanum.add(123);
        listanum.add(30);
        listanum.add(87);
        listanum.add(298);
        listanum.add(302);
        listanum.add(5);
        listanum.add(30);

        ArrayList<Integer> listmultiplicar=new ArrayList<>();
        listmultiplicar.add(3);
        listmultiplicar.add(4);
        listmultiplicar.add(5);
        ArrayList<Integer>newlist=new ArrayList<>();

        ArrayList<String> nombres=new ArrayList<>();
        Map<Integer,List<String>> newListS=new HashMap<>();
        nombres.add("felipe");
        nombres.add("juan");
        nombres.add("santi");
        nombres.add("lauta");




        do {
            System.out.println("ingrese el num del ejercicio q desee del 1 al 15  ");
            opcion=scanner.nextInt();

            switch (opcion){

                case 1:
                    newlist= (ArrayList<Integer>) listanum.stream()
                            .filter(n-> n %2==0)
                            .collect(Collectors.toList());

                    System.out.println(newlist);


                    break;

                case 2:
                    nombres.stream()
                            .map(String::toUpperCase)
                            .forEach(System.out::println);

                    break;

                case 3:
                    listanum.stream()
                            .sorted()
                            .forEach(System.out::println);

                    break;

                case 4:
                    count= (int) listanum.stream()
                            .filter(n -> n>7)
                            .count();

                    System.out.println(count);
                    break;

                case 5:
                    newlist= (ArrayList<Integer>) listanum.stream()
                            .limit(5)
                            .collect(Collectors.toList());

                    System.out.println(newlist);

                    break;

                case 6:
                    newlist= (ArrayList<Integer>) nombres.stream()
                            .map(String::length)
                            .collect(Collectors.toList());

                    System.out.println(newlist);
                    break;

                case 7:
                    System.out.println(nombres.stream()
                            .reduce("" ,(acumulador, palabra)-> (acumulador+palabra) + ", "));

                    break;

                case 8:
                    listanum.stream()
                            .distinct()
                            .forEach(System.out::println);

                    break;

                case 9:
                    listanum.stream()
                            .sorted(Comparator.reverseOrder())
                            .limit(3)
                            .forEach(System.out::println);


                    break;

                case 10:
                    newListS=  nombres.stream()
                            .collect(Collectors.groupingBy(String::length));


                    System.out.println(newListS);
                    break;

                case 11:
                    System.out.println(listmultiplicar.stream()
                            .reduce(1 ,(acumulador, actual)->acumulador*actual));
                    break;

                case 12:
                    System.out.println(nombres.stream()
                            .reduce("",(acumulador,actual)->  actual.length() > acumulador.length() ? actual : acumulador ));
                    break;

                case 13:
                    System.out.println(listanum.stream()
                            .map( n-> n.toString())
                            .collect(Collectors.joining("-")));
                    break;

                case 14:
                    System.out.println(listanum.stream()
                            .collect(Collectors.partitioningBy(t -> t%2 ==0)));

                    break;

                case 15:
                    System.out.println(listmultiplicar.stream()
                            .filter(t-> t %2 !=0)
                            .map(t-> t*t)
                            .reduce(0,(acumulador,actual)-> acumulador+actual));



                    break;



            }

        }while (opcion !=0);

    }
}
