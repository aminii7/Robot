package org.iesalandalus.programacion.robot.modelo;

public record Zona(int alto, int ancho) {
    public static final int ANCHO_MINIMO = 10;
    public static final int ANCHO_MAXIMO = 100;
    public static final int ALTO_MINIMO = 10;
    public static final int ALTO_MAXIMO = 100;

    public Zona(){
        this(10,10);
    }

    public Zona {
       validarAncho(ancho);
       validarAlto(alto);
    }
    private void validarAncho(int ancho) {
        if (ancho < ANCHO_MINIMO || ancho > ANCHO_MAXIMO) {
            throw new IllegalArgumentException("El ancho tiene que estar en 10 y 100");
        }
    }

    private void validarAlto(int alto) {
        if (alto < ALTO_MINIMO || alto > ALTO_MAXIMO) {
            throw new IllegalArgumentException("El alto tiene que estar entre 10 y 100");
        }
    }
    public Coordenada getCentro() {
        return new Coordenada(ancho / 2,alto / 2);
    }
    public boolean pertenece (Coordenada coordenada) {
        if (coordenada == null) {
            return false;
        }
        return coordenada.x() >= 0 && coordenada.x() < ancho && coordenada.y() >= 0 && coordenada.y() <alto;
        }

    }

