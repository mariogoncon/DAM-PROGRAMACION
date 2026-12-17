import controler.Concesionario;
import model.Coche;

import java.util.Scanner;

public class MainConcesionario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Concesionario concesionario = new Concesionario();
        String marca, modelo, color;
        int bastidor, precio, cv;
        int opcion=0;
        System.out.println("¡BIENVENIDO A NUESTRO CONCESIONARIO!");
        do {
            System.out.println();
            System.out.println("Menú Principal");
            System.out.println("--------------");
            System.out.println("1. Agregar Coche");
            System.out.println("2. Eliminar Coche");
            System.out.println("3. Buscar Coche");
            System.out.println("4. Mostrar coches");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opcion: ");
            System.out.println();
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.print("Indica la marca del coche: ");
                    marca = sc.next();
                    System.out.print("Indica el modelo del coche: ");
                    modelo = sc.next();
                    System.out.print("Indica el color del coche: ");
                    color = sc.next();
                    System.out.print("Indica los CV del coche: ");
                    cv = sc.nextInt();
                    System.out.print("Indica el precio del coche: ");
                    precio = sc.nextInt();
                    System.out.print("Indica el bastidor del coche: ");
                    bastidor = sc.nextInt();
                    Coche agregado = concesionario.addCoche(new Coche(marca, modelo, color, bastidor, cv, precio));
                }
                case 2 -> {
                    System.out.print("Indica el número de bastidor del coche: ");
                    bastidor = sc.nextInt();
                    concesionario.deleteCoche(bastidor);
                }
                case 3 -> {
                    System.out.print("Indica el número de bastidor del coche que desea buscar: ");
                    bastidor = sc.nextInt();
                    concesionario.searchCoche(bastidor);

                }
                case 4 -> {
                    concesionario.mostarCoches();

                }
            }

        }while(opcion!=5);

    }
}
