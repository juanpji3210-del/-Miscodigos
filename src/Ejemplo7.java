import java.util.Scanner;
public class Ejemplo7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String contra="Juan27";

        String entrada;

        int intentos=3;

        boolean correcto=false;

        while(intentos>0 && !correcto) {
            System.out.println("Pon la contraseña");
            entrada = scanner.nextLine();
            intentos--;
            if(entrada.equals(contra)) {
                correcto=true;
                System.out.println("Tu Contraseña es correcta");
            } else if (intentos>0) {
                System.out.println("vuelvelo a intentar"+intentos);
            }
        }if (!correcto) {
            System.out.println("Ya no tienes mas intentos");
            }
        }
    }