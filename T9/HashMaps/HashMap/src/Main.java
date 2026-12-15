import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        Coche coche = new Coche("Seat", "León", 50000, 54124548);
        Coche coche1 = new Coche("Renault", "Megane", 55000, 54598548);
        Coche coche2= new Coche("Mercedes", "AMG", 1250000, 78524548);
        Coche coche3 = new Coche("Citroen", "Picasso", 5000, 32654897);

        HashMap<Integer, Coche> coches = new HashMap<>();

        coches.put(coche.getNBastidor(), coche);
        coches.put(coche1.getNBastidor(), coche1);
        coches.put(coche2.getNBastidor(), coche2);
        coches.put(coche3.getNBastidor(), coche3);

        coches.get(78524548).mostrarDatos();




    }
}
