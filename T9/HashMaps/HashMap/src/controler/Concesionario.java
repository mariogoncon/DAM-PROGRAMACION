package controler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Coche;

import java.util.HashMap;

@Getter @Setter

public class Concesionario {

    private HashMap<Integer, Coche>coches;
    private double caja;

    public Concesionario (){
        coches = new HashMap<>();
    }

    public void addCoche(Coche coche){
        Coche agregado = coches.put(coche.getNBastidor(), coche);
        System.out.println("Coche agregado");
    }

    public void deleteCoche(Coche coche){
        coches.remove(coche.getNBastidor());
    }

    public void buscarCoche(Coche coche){

    }

    public void mostarCoches(){
        for ( Coche item : coches.values()){
            item.mostrarDatos();
        }
    }


}
