import java.util.Scanner;

public class bisiesto {
    public static void main (String[]args) {
        //Crea un programa que pida al usuario un año y determine si es bisiesto o no.

        //2.	Es divisible por 400.
        //Usa if anidados para comprobar estas condiciones. Por ejemplo, primero comprueba si es divisible por 4 y,
        // dentro de ese if, comprueba las demás condiciones.
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce un año:");
        int fecha = lector.nextInt();

        if (fecha % 4 == 0) {
            if (fecha % 100 == 0) {
                if (fecha % 400 == 0) {
                    System.out.println("Es un año bisiesto");
                } else {
                    System.out.println("No es un año bisiesto");
                }
            } else {
                System.out.println("Es un año bisiesto");
            }
        } else {
            System.out.println("No es un año bisiesto");
        }
    }
}