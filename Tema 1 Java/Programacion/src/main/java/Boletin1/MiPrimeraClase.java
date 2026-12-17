package Boletin1;

import java.util.Scanner;

public class MiPrimeraClase {
    static void main() {
        int contador = 0;
        long enteroLargo = 100000000000L;
        System.out.println(contador);

        int entero2 = 0;

        char letra = 'A';
        String cadena = "Hola";
        float variableDecimal = 0;
        double variableDecimalLargo = 0;
        int cONtador = 0;
        final int CONTADOR = 0;
        // Es una constante Palabra reservada final  TODO CON MAYUSCULAS
        final double PI = 3.14;
        // Comentario
        /* Comentario de varias lineas
         **/
        String $impuesto;
        String registro1;
        String main;
        String direccion;
        // String 1registro; Fallo
        String diseño;
        String archivo_3;
        // String nombre y direccion; Fallo
        String dirección;

        double precio, descuento; //declarando dos variables de tipo doble (decimal tipo largo) Long l
        //Float decimal tipo corto F
        precio = 50.0;
        descuento = 8.15;
        // evaluacion peresoza (and &&), (or ||)
        // (and &), (or |), (not !)
        long entero = 100000000L;
        float division = 0.99F;
        int numero = 30;
        int resultado = (int) division;
        System.out.println(resultado);
        int i = 10;
        int j = 12;
        if ((i < j) || (i = 3) > 5)
            System.out.println("i:" + i);
        if ((i < j) | (i = 3) > 5)
            System.out.println("i:" + i);

        int conta = 10;
        int suma = 4;
        conta += suma;
        System.out.println(conta);
        System.out.println(suma);
        System.out.println("---------");

        int conta2 = 10;
        int suma2 = 4;
        conta2 -= suma2;
        System.out.println(conta2);
        System.out.println(suma2);
        System.out.println("---------");

        int conta3 = 10;
        int suma3 = 4;
        conta3 = +suma3;
        System.out.println(conta3);
        System.out.println(suma3);
        System.out.println("---------");

        int conta4 = 10;
        int suma4 = 4;
        conta4 = -suma4;
        System.out.println(conta4);
        System.out.println(suma4);
        System.out.println("---------");

        boolean esMayorDe18 = false;
        if (!esMayorDe18) {
            System.out.println("Puede votar");
            System.out.println("Sigo");
        } else {
            System.out.println("No puede votar");
        }

        int a = 4;
        int b = a == 4 ? a + 5 : 6 - a;
        b = a > 4 ? a * 7 : a + 8;

        //? es un if, : es un else
        int x = 23;
        int y = 33;
        int z = 43;
        int result = (x > y) ? (x > z ? x : z) : (y > z ? y : z);
        System.out.println(result);

        int switchNumero = 0;
        switch (switchNumero) {
            case 0:
                System.out.println("0");
                break;
            case 1:
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            case 3:
                System.out.println("3");
                break;
            default:
                System.out.println("si");
                break;
        }

        //La funcion Scanner hace que puedas introducir por teclado y la funcion while
        Scanner sc = new Scanner(System.in);
        boolean sigue = true;
        int hola = 0;
        while (sigue) {
            System.out.println("Dime la edad: ");
            hola = sc.nextInt();
            if (hola > 0) {
                System.out.println("Sigue");
            } else {
                System.out.println("No sigue");
                sigue = false;
            }
        }

        //do while
        int m = 2;
        do {
            m++;
            System.out.println("m: " + m);
        } while (m < 8);

        // for
        for (i = 1; i < 3; i++) {
            System.out.println("i: " + i);
        }
    }
}
