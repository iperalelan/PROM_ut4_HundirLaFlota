package es.masanz.ut4;

import es.masanz.ut4.Utils.Util;

import java.util.Random;

public class Barco {

    private int fila;
    private int columna;
    private boolean esVertical;
    private int longitud;
    private int vidas;
    private String color;

    public Barco(int fila, int columna, boolean esVertical, int longitud, String color) {
        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;
        this.longitud = longitud;
        if (longitud < Util.LONG_MIN_BARCO){
            this.longitud = Util.LONG_MIN_BARCO;
        }
        if (longitud > Util.LONG_MAX_BARCO){
            this.longitud = Util.LONG_MAX_BARCO;
        }
        this.color = color;
        this.vidas = Util.VIDAS_BARCO;


    }

    public Barco(){
        Random generador = new Random();
        this.fila = generador.nextInt(0,Util.ALTURA_TABLERO);
        this.columna = generador.nextInt(0,Util.ANCHURA_TABLERO);
        if (generador.nextInt(0,2) == 0){
            this.esVertical = true;
        } else {
            this.esVertical = false;
        }

        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO,Util.LONG_MAX_BARCO + 1);
        this.vidas =Util.VIDAS_BARCO;
        int numAleatorio = generador.nextInt(0,5);
        if (numAleatorio == 0){
            this.color = Util.ROJO;
        } else if (numAleatorio == 1) {
            this.color = Util.AMARILLO;
        }else if (numAleatorio == 2) {
            this.color = Util.CIAN;
        }else if (numAleatorio == 3) {
            this.color = Util.MAGENTA;
        }else if (numAleatorio == 4) {
            this.color = Util.AZUL;
        }



    }
    @Override
    public String toString() {
        return color+"Barco{" +
                "fila:" + fila +
                ", columna:" + columna +
                ", esVertical:" + esVertical +
                ", longitud:" + longitud +
                ", vidas:" + vidas +
                '}' + Util.RESET;
    }
}
