package model;
import lombok.Getter;
import lombok.Setter;

import java.util.Locale;

@Getter
@Setter


public class Coche {
    private String marca;
    private String modelo;
    private String color;
    private int cv;
    private int precio;
    private int nBastidor;

    public Coche(String marca, String modelo, String color, int nBastidor, int cv, int precio) {
        this.marca = marca.toUpperCase();
        this.modelo = modelo.toUpperCase();
        this.color = color.toUpperCase();
        this.nBastidor = nBastidor;
        this.cv = cv;
        this.precio = precio;
    }

    public void mostrarDatos(){
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Color: "+color);
        System.out.println(cv+"CV");
        System.out.println("Nº Bastidor: "+nBastidor);
        System.out.println("Precio: "+precio+"€");
        System.out.println();


    }
}
