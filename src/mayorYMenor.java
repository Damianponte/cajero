import java.util.Scanner;

public class mayorYMenor {
    public static void main(String []args){
      //  Pide tres números y determina cuál es el mayor de los tres.

        int[] numero=new int[3];
        Scanner lector=new Scanner(System.in);
        for(int i=0;i< numero.length;i++){
            System.out.println("elije un numero");
            numero[i]= lector.nextInt();

        }
        System.out.print("los numeros son:");
        for(int i=0;i< numero.length;i++){
            System.out.print(numero[i] + " ");
        }
        System.out.println(" ");

        System.out.println("cual es el mayor?");
        int mayor=numero[0];
        for (int i=0;i<numero.length;i++){
            if(numero[i]>mayor){
                mayor=numero[i];
            }

        }
        System.out.println("el numero mayor es: "+ mayor );

        System.out.println("");
        System.out.println("calculando el menor");
        int menor=numero[0];
        for(int i=0;i<numero.length;i++){
            if(numero[i]<menor){
                menor=numero[i];
            }
        }
        System.out.println("el numero menor es: "+ menor );

    }


}
