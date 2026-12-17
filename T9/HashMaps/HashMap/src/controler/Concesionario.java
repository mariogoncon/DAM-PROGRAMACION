package controler;
import lombok.Getter;
import lombok.Setter;
import model.Coche;
import java.util.HashMap;
@Getter @Setter

public class Concesionario {

    private HashMap<Integer, Coche> coches;
    private double caja;

    public Concesionario() {

        coches = new HashMap<>();
    }

    public Coche addCoche(Coche coche) {
        if (coches.containsKey(coche.getNBastidor())) {
            System.out.println();
            System.out.println("Agregando...");
            System.out.println();
            System.out.println("Error al agregar el coche, el Nº de bastidor ya está registrado");
            System.out.println();
        } else {
            coches.put(coche.getNBastidor(), coche);
            System.out.println();
            System.out.println("Agregando...");
            System.out.println();
            System.out.println("¡Coche agregado correctamente!");
            System.out.println();
        }
        return coche;
    }

    public void mostarCoches() {
        System.out.println();
        System.out.println("Inventario de coches");
        System.out.println("--------------------");
        for (Coche item : coches.values()) {
            System.out.println();
            item.mostrarDatos();
        }

    }

    public void deleteCoche(Integer nBastidor) {
        if (coches.containsKey(nBastidor)) {
            coches.remove(nBastidor);
            System.out.println();
            System.out.println("Eliminando...");
            System.out.println();
            System.out.println("¡Coche eliminado correctamente!");
            System.out.println();
        } else {
            System.out.println();
            System.out.println("¡Error al eliminar el coche, no está registrado!");
            System.out.println();
        }
    }

    public void searchCoche(Integer nBastidor) {
        if (coches.containsKey(nBastidor)) {
            System.out.println();
            System.out.println("Buscando...");
            System.out.println();
            System.out.println("Búsqueda finalizada correctamente");
            System.out.println("---------------------------------");
            coches.get(nBastidor).mostrarDatos();
        } else {
            System.out.println();
            System.out.println("Buscando...");
            System.out.println();
            System.out.println("Búsqueda finalizada correctamente");
            System.out.println("---------------------------------");
            System.out.println("¡No hay registro del Nº de bastidor!");
            System.out.println();
        }
    }
}

