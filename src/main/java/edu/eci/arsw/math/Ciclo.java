package edu.eci.arsw.math;

public class Ciclo extends Thread implements Runnable {
    private int intervalo;

    public static int getDigits (int intervalo) {
        if (intervalo < 0) {
            throw new RuntimeException("ntervalo Incorrecto.");
        }
        
        return intervalo;

        }

    }
