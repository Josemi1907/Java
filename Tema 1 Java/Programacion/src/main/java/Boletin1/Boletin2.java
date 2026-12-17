package Boletin1;

import java.util.Scanner;

public class Boletin2 {
    public static void main() {
        //1.Realiza la traza
        int a = 10;
        int b = -5;
        a = +b;

        System.out.println(a);
        System.out.println(b);
        System.out.println("--------");

        //2.Considera ahora que la línea trece es a = b++; y realiza la traza
        int aa = 10;
        int bb = -5;
        aa = bb++;

        System.out.println(aa);
        System.out.println(bb);
        System.out.println("--------");

        //3. Realiza la traza:
        int x = 15;
        int y = 10;
        x += y;
        y = +5;
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("--------");

        //4. Realiza la traza:
        int xx = 15;
        int yy = 10;
        xx += yy;
        yy += xx;
        System.out.println("xx = " + xx);
        System.out.println("yy = " + yy);
        System.out.println("--------");

        //5. Realiza la traza:
        int z = 5;
        System.out.println("z antes de z++: " + z);
        System.out.println("z++ devuelve: " + z++);
        System.out.println("z despues de z++: " + z);
        System.out.println("--------");

        //6. Realiza la traza:
        int zz = 5;
        System.out.println("zz antes de ++zz: " + zz);
        System.out.println("++zz devuelve: " + ++zz);
        System.out.println("zz despues de ++z: " + zz);
        System.out.println("--------");

        /* 7. Realiza la traza y luego traduce la instrucción de la línea que tiene
        el operador ? a su equivalente código usando el if y else **/
        int numero = 7;
        String resultado = (numero % 2 == 0) ? "Par" : "Impar";
        System.out.println("El numero " + numero + " es: " + resultado);
        System.out.println("--------");

        /* 8. Realiza un programa que:
                a. te pida la edad
                b. Si la edad es mayor que 60, el descuento a aplicar
                será de un 30%, si es menor, el descuento será de un 10%.
                c. Luego pide que te digan el precio de un producto
                d. y calcula su descuento
                Hazlo primero con if y else y luego reescribe el código
                para que las condiciones se hagan con ? **/

        // if else
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();
        System.out.println("Ingrese el precio: ");
        float precio = sc.nextFloat();
        float descuento = 0f;
        if (edad > 60) {
            descuento = precio * 0.3f;
            descuento -= precio;
            System.out.println("Se aplica descuento de 30%  a " + precio + " = " + -descuento);
        } else {
            descuento = precio * 0.1f;
            descuento -= precio;
            System.out.println("Se aplica descuento de 10% a " + precio + " = " + -descuento);
        }
        System.out.println("--------");

        // ? :
        System.out.print("Ingrese la edad: ");
        int edad2 = sc.nextInt();
        System.out.println("Ingrese el precio: ");
        float precio2 = sc.nextFloat();
        float descuento2 = 0f;
        float result = (edad2 > 60) ?
                (descuento2 = precio2 * 0.3f) : (descuento2 = precio2 * 0.1f);
        descuento2 -= precio2;
        System.out.println("Se aplica descuento a " + precio2 + " = " + -descuento2);

    }
}
