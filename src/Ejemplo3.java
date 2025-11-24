import java.util.Scanner;
    public class Ejemplo3 {
        static void main() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Neceitas 5 mil pesos para comprar para comprar un gaseosa ¿Cuanto dinero tienes para comprar la gaseosa?");
            int Dinero=sc.nextInt();
            // Lee cuanto es
            String plata=(Dinero<5000?"No tienes Dinero para comprarlo" : "Si tienes dinero para comprarlo");
            System.out.println(plata);

    }
}
