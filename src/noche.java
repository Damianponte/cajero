import java.util.Scanner;

public class noche {
    public static void main(String[] args) {
       // 1.	Saca por consola un mensaje de bienvenida “Vamos a tomar el aire. Bienvenido”.
       // 2.	Haz que existan las variables nivelAlcohol = 0.0,
        // precioChupito = 3, precioCaña = 1.8, precioCombinado =
        // 8, nivelChupito = 0.25, nivelCaña =  0.1 y nivelCombinado = 0.4.
        System.out.println("Vamos a tomar el aire.Bienvenido!");
        double nivelAlcohol=0.0;
        int precioChupito=3;
        double precioCaña=1.8;
        double precioCombinado=8;
        double  nivelChupito = 0.25;
        double nivelCaña =  0.1;
        double nivelCombinado=0.4;
        String nombre="";
        int edadCliente=0;
        double dineroCliente=0;
        String caña="caña";
        String chupito="chupito";
        String combinado="combinado";

        //  3.	Introduce por teclado un nombre de cliente y guárdalo en una variable.
        // 4.	Introduce una edad de cliente y guárdalo en una variable.
        // 5.	Introduce una cantidad de dinero que quieres que tenga el cliente.

        Scanner entrada=new Scanner(System.in);
        System.out.println("como te llamas???");
        nombre=entrada.nextLine();
        System.out.println("cual es tu edad?");
        edadCliente=entrada.nextInt();
        entrada.nextLine();
        System.out.println("cuanto dinero dispones");
        dineroCliente=entrada.nextInt();
        entrada.nextLine();
        String consumicion="";
        System.out.println(" el cliente "+ nombre + " con " + edadCliente + " años de edad,tiene " + dineroCliente + "euros ");


        System.out.println("Bienvenido al Jardín,la mejor discoteca de la ciudad,");
         if(edadCliente>18){
             System.out.println("para poder entrar necesitas hacer la prueba de alcoholemia,");
             nivelAlcohol=entrada.nextDouble();
             if(nivelAlcohol<1.2){
                 System.out.println("Puedes pasar, disfruta de la noche");
             }else{
                 System.out.println("No puedes pasar en esas condiciones");
             }

         }else {
             System.out.println("lo sentimos no tienes la edad reglamentaria para poder entrar,");
         }
             while(dineroCliente>0 && nivelAlcohol<1.2){
                 System.out.println("que quieres tomar?caña,chupito,o combinado");
                 consumicion=entrada.nextLine();
                 if(consumicion.equalsIgnoreCase(caña)){
                     dineroCliente=dineroCliente-precioCaña;

                     nivelAlcohol=nivelAlcohol+nivelCaña;


                 }else if(consumicion.equalsIgnoreCase(chupito)){
                     dineroCliente=dineroCliente-precioChupito;

                     nivelAlcohol=nivelAlcohol+nivelChupito;

                 }else if(consumicion.equalsIgnoreCase(combinado)){
                     dineroCliente=dineroCliente-precioCombinado;

                     nivelAlcohol=nivelAlcohol+nivelCombinado;
                 }else{
                     System.out.println("no tenemos eso");

                 }
                 System.out.println("Aqui tienes");
                 System.out.println("te quedan " + dineroCliente + " euros");
                 System.out.println("tu nivel de alcohol en sangre es: " + nivelAlcohol);

             }


    }
}
