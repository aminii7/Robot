package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

import static org.iesalandalus.programacion.robot.modelo.Orientacion.*;

public class Robot {
    private Zona zona;
    private Coordenada coordenada;
    private Orientacion orientacion;

    public Robot(){
        zona = new Zona();
        coordenada = zona.getCentro();
        orientacion = Orientacion.NORTE;
    }

    public Robot (Zona zona){
        this();
        setZona(zona);
    }

    public Robot (Zona zona, Orientacion orientacion){
        this();
        this.zona = zona;
        setOrientacion(orientacion);
    }

    public Robot (Zona zona, Orientacion orientacion, Coordenada coordenada){
        Zona setZona = (zona);
        Orientacion setOrientacion = (orientacion);
        Coordenada setCoordenada = (coordenada);
    }

    public Zona getZona(){
        return zona;
    }

    public void setZona(Zona zona) {
        Objects.requireNonNull(zona,"Zona no puede ser nula");
        this.zona = zona;
    }

    public Orientacion getOrientacion(){
        return orientacion;
    }

    public setOrientacion(Orientacion orientacion) {
        Objects.requireNonNull(orientacion, "Orientación no puede ser nula");
        this.orientacion = orientacion;
    }

    public Coordenada getCoordenada(){
        return coordenada;
    }

    public setCoordenada(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "Coordenada no puede ser coordenada");
        this.coordenada = coordenada;
    }

    public void avanzar(Coordenada coordenada) {
        switch (orientacion){
            case NORTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
            case SUR -> new Coordenada(coordenada.x(),coordenada.y() + 1);
            case ESTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
            case OESTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
            case NORESTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
            case SURESTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
            case NOROESTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
            case SUROESTE -> new Coordenada(coordenada.x(), coordenada.y() + 1);
        }
    }

    public girarALaDerecha(Orientacion orientacion){
        switch (orientacion){
            case SUROESTE -> SUROESTE;
            case NOROESTE -> NOROESTE;
            case SURESTE -> SURESTE;
            case NORESTE -> Orientacion.NORESTE;
            case OESTE -> Orientacion.OESTE;
            case ESTE -> Orientacion.ESTE;
            case SUR -> Orientacion.SUR;
            case NORTE -> Orientacion.NORTE;
        }
    }

    public girarALaIzquierda(Orientacion orientacion){
        switch (Orientacion orientacion) {
            case SUROESTE -> SUROESTE;
            case NOROESTE -> NOROESTE;
            case SURESTE -> SURESTE;
            case NORESTE -> Orientacion.NORESTE;
            case OESTE -> Orientacion.OESTE;
            case ESTE -> Orientacion.ESTE;
            case SUR -> Orientacion.SUR;
            case NORTE -> Orientacion.NORTE;
        }
    }
}
