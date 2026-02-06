import java.util.Scanner;
public class CicloFor{

    public static void main(String[] args) {
        int numero, resultado;

        Scanner sc =new Scanner(System.in);
        System.out.println("Ingresa el numero que desea multiplicar");
        numero = sc.nextInt();
        for(int i = 1;i <=10; i++){
            resultado = numero * i;
            System.out.println("el resultado de la multiplicacion es: " + resultado);
        }

    }

    
}