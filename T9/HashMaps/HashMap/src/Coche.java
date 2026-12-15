import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor  @AllArgsConstructor


public class Coche {

    private String marca;
    private String modelo;
    private int precio;
    private int cv;
    private int nBastidor;


    public Coche(String marca, String modelo, int precio, int nBastidor) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        int cv;
        this.nBastidor = nBastidor;
    }

    public void mostrarDatos(){
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Precio: " + this.precio);
        System.out.println("NºBastidor: " + this.nBastidor);
    }
}
