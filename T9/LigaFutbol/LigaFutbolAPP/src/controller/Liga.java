package controller;

import model.Equipo;
import model.Jugador;
import model.Partido;

import java.util.ArrayList;

public class Liga {

    //----------------ATRIBUTOS-----------------

    private String nombre;
    private ArrayList<Equipo> equipos;
    private ArrayList<Jugador> jugadores;
    private Equipo campeon;
    private ArrayList<Partido>partidos;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(ArrayList<Equipo> equipos) {
        this.equipos = equipos;
    }

    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(ArrayList<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public Equipo getCampeon() {
        return campeon;
    }

    public void setCampeon(Equipo campeon) {
        this.campeon = campeon;
    }

    public ArrayList<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(ArrayList<Partido> partidos) {
        this.partidos = partidos;
    }

//----------------CONSTRUCTORES-----------------
    public Liga(){}

    public Liga(String nombre){
        this.nombre = nombre;
        this.equipos = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.partidos = new ArrayList<>();
        // equipo, partido, jugadores == null;
    }

//----------------MÉTODOS-----------------
    public void inscribirEquipo(Equipo equipo){
        this.equipos.add(equipo);
    }

    public void mostrarEquipos() {
        System.out.println();
        System.out.println("EQUIPOS DE LALIGA");
        System.out.println("--------------------");
        for (Equipo item : equipos) {
            System.out.println(item.getNombre());
        }
    }
}
