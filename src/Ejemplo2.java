import java.util.Scanner;

public class Ejemplo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Despeja 2x=4 y dime el valor de x: ");
       int Respuesta = sc.nextInt();  // Lee número
        String Resultado=(Respuesta == 2 ? "Correcto" : "Malo");
        System.out.println(Resultado);
    }
}