package TallerEjercicio4;

import java.util.Scanner;

public class Ordenar {
    public Teatro[][] llenarAsientos(int n,Scanner sc){
        Teatro[][] asiento = new Teatro[n][n];
        for (int i = 0; i < asiento.length; i++) {
            for (int j = 0; j < asiento.length; j++) {
                Teatro m = new Teatro();
                System.out.println("Ingrese el numero del asiento: ");
                m.setNumero(sc.nextInt());
                System.out.println("Ingrese el numero de la fila: ");
                m.setFila(sc.nextInt());
                System.out.println("Ingrese precio del asiento: ");
                m.setPrecio(sc.nextInt());
                asiento[i][j] = m;
            }
        }
        return asiento;
    }

    public void ordenarAsientos(Teatro[][] asientos){
        for (int i = 0; i < asientos.length; i++) {
            for (int k = 0; k < asientos[i].length; k++) {
                for (int j = 0; j < asientos[i].length-1-k; j++) {
                    Teatro tempo;
                    if (asientos[i][j].getPrecio()>asientos[i][j+1].getPrecio()){
                        tempo = asientos[i][j];
                        asientos[i][j] = asientos[i][j+1];
                        asientos[i][j+1] = tempo;
                    }
                }
            
            }
        }
    }

    public void mostrarAsientos(Teatro[][] asientos){
        for (int i = 0; i < asientos.length; i++) {
            System.out.println("Fila " + i + ":");
            for (int j = 0; j < asientos[i].length; j++) {
                System.out.print(
                    "[Num: " + asientos[i][j].getNumero() +
                    ", Precio: " + asientos[i][j].getPrecio() + "] "
                );
            }
            System.out.println(); 
        }
    }

}
