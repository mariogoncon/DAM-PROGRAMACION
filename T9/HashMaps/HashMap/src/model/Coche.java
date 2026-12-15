package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Coche {
    private String marca;
    private String modelo;
    private String color;
    private int cv;
    private int precio;
    private int nBastidor;

    public Coche(String marca, String modelo, int nBastidor, int cv, int precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.nBastidor = nBastidor;
        this.cv = cv;
        this.precio = precio;
    }

    public void mostrarDatos(){
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Color: "+color);

    }
}
