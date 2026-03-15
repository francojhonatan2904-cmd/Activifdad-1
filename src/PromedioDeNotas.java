import java.util.Scanner;

public class PromedioDeNotas {

    public static void main (String[] args) {

        Scanner sc= new Scanner(System.in);

        System.out.println("Ingrese la primera nota: ");
        double primera = sc.nextDouble();

        System.out.println("Ingrese la segunda nota: ");
        double segunda = sc.nextDouble();

        System.out.println("Ingrese la tercera nota: ");
        double tercera = sc.nextDouble();

        double promedio = (primera + segunda + tercera)/3;

        System.out.println("El promedio es: " + promedio);

    }
}