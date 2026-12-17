
package JavaBoletin4;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main() {
        int a = 25;
        int b = 28;
        int c = 31;
        int d = 29;
        int suspendidos = 0;
        boolean sobresalientes = false;
        String nombre;
        float mediaMayor = 0;
        String nombreMayorMedia = "";
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el grupo: ");
        String grupo = sc.nextLine();
        System.out.println("Grupo: " + grupo);
        System.out.println("Ingrese numero de alumnos: ");
        int alumnos = sc.nextInt();
        sc.nextLine();
        for (int i = 1; i <= alumnos; i++) {
            System.out.println("Ingrese el nombre del alumno:  ");
            nombre = sc.nextLine();
            System.out.println(" Dame la nota del primer trimestre:");
            int trimestre1 = sc.nextInt();
            sc.nextLine();
            System.out.println(" Dame la nota del segundo trimestre:");
            int trimestre2 = sc.nextInt();
            sc.nextLine();
            System.out.println(" Dame la nota del tercero trimestre:");
            int trimestre3 = sc.nextInt();
            sc.nextLine();
            float suma = (trimestre1 + trimestre2 + trimestre3) / 3f;
            System.out.println("Media" + suma);
            if (suma > mediaMayor) {
                mediaMayor = suma;
                nombreMayorMedia = nombre;
            }
            if (suma < 5) {
                suspendidos = ++suspendidos;
            }
            if (suma >= 9) {
                sobresalientes = true;
            }
        }
        System.out.println("El alumno con mayor media es " + nombreMayorMedia + " con una media de : " + mediaMayor);
        System.out.println("Han suspendidos: " + suspendidos);
        if (sobresalientes) {
            System.out.println("Existen sobresalientes");
        }
    }
}

