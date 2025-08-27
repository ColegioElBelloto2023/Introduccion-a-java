public class Main {
    public static void main(String[] args) {

        int a = 4;
        int b = 6;
        int c = 1;

        int suma = a + b;
        int resta = a - b;
        int multipicacion = a * b;
        double division = (double)a/b;
        int modulo = a%b;
        //int incremento = a++;
        int decremento = --b;
        System.out.println("SUMA: " + suma);
        System.out.println("RESTA: " + resta);
        System.out.println("PRODUCTO: " +  multipicacion);
        System.out.println("DIVISION: " +  division);
        System.out.println("MODULO: " + modulo);
        System.out.println("DECREMENTO DE B: " + decremento);
        //System.out.println("INCREMENTO DE A: " + a++);
        //System.out.println(a);

        System.out.println(a<b);
        System.out.println(a>b);
        System.out.println(a==b);
        System.out.println(a!=b);

        System.out.println(a<b && c<b);
        System.out.println(a>b && c<b); // a = 4, b = 6 , c = 1
        System.out.println(a>b || c<b);


    }
}