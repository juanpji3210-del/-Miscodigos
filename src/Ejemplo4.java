import java.util.Scanner;
 public class Ejemplo4 {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("¿Del 1 al 10 cuanta hambre tienes?");
        int hambre=sc.nextInt();
        String Hambre=(hambre<7 ? "Poca Mucha Hambre" : "Mucha Hambre");
        System.out.println(Hambre);

    }
}
