package TallerEjercicio4;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ordenar o = new Ordenar();
        int n;
        System.out.println("Ingrese la cantidad de asientos del teatro: ");
        n=sc.nextInt();
        Teatro[][] t;
        t = o.llenarAsientos(n,sc);
        System.out.println("Teatro antes de ordenar ");
        o.mostrarAsientos(t);
        o.ordenarAsientos(t);
        System.out.println("Teatro despues de ordenar ");
        o.mostrarAsientos(t);
        
    }
}
