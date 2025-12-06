import java.util.Scanner;

public class ejerciciosRepaso {
    public static void main(String[] args) {

       // Desarrollar un programa que simule las operaciones básicas de un cajero automático.
        // El usuario empieza con un saldo inicial
        // y puede realizar operaciones hasta que decida salir.
        Scanner lector=new Scanner(System.in);
        int saldo=3200;
        int dineroIntroducido=0;
        int dineroRetirado=0;
        int opcion=0;
        String continuar="";
        do{


            System.out.println("1. Consultar saldo");
            System.out.println("2. ingresar saldo");
            System.out.println("3. retirar dinero");
            System.out.println("4. sair ");

            System.out.println("elije una opcion");
            opcion=lector.nextInt();

            if(opcion==1){
              System.out.println(" tu saldo es" + saldo + " euros");

            } else if (opcion==2) {

                System.out.println(" cuanto quieres introducir?");
                dineroIntroducido= lector.nextInt();

                saldo=saldo + dineroIntroducido;

                System.out.println("has introducido " + dineroIntroducido + " euros");
                System.out.println("tu saldo hora es " + saldo + "euros" );

            } else if (opcion==3){
              while(saldo>0){
                  if(saldo>=dineroRetirado){
                      System.out.println("Cuanto quieres sacar");
                      dineroRetirado= lector.nextInt();
                      saldo=saldo-dineroRetirado;
                      System.out.println("has sacado "+ dineroRetirado);
                      System.out.println("te queda " + saldo + " euros");
                      System.out.println("quieres continuar??s/n");
                      lector.nextLine();
                      continuar= lector.nextLine();


                      if(continuar.equalsIgnoreCase("n") ){
                          System.out.println("has salido");
                          break;
                      }else{
                          System.out.println("vuelve a repetir");
                      }


                  }else{
                      System.out.println("saldo insuficiente");
                  }

              }
            }

        }while(opcion !=4);

    }

}