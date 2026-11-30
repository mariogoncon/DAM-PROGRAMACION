package model;

import java.util.ArrayList;

public class Partido {

    //----------------ATRIBUTOS-----------------

    private Equipo equipoLocal, equipoVisitante;
    private int golesLocal, golesVisitante;
    private String fecha;

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(Equipo equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    //----------------CONSTRUCTORES-----------------

    public Partido() {}

    public Partido(Equipo equipoLocal, Equipo equipoVisitante ) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
    }


    //----------------MÉTODOS-----------------

    public void disputar(){}
}
