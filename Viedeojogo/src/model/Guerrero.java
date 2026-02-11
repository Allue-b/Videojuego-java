package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Guerrero extends Personaje implements Ofensivo{
    private int fuerza;
    Scanner sc=new Scanner(System.in);
    public Guerrero(String nombre) {
        super(nombre);
        this.fuerza = 2;
    }

    public Guerrero() {
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public void entrenar(){
        if (fuerza<5){
            setFuerza(getFuerza()+1);
            System.out.println("Fuerza aumentada +1. Fuerza actual "+getFuerza());
        }
    }
    @Override
    public void atacar(Personaje p) {

        System.out.printf("El Guerrero ha atacado con %d puntos de ataque a %s\n",getFuerza()*20,p.getNombre());
        p.recibirDanio(getFuerza()*20);  
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("fuerza = " + fuerza);
        System.out.println("___________________________________________________________________");
    }

    @Override
    public void getCooldowns() {
        System.out.println("El Guerrero puede: ");
        System.out.println("1-Atacar (Ataca a un enemigo con 20 * la fuerza que tenga (actualmente "+getFuerza()+"))");
        System.out.println("2-Entrenar (Usa tu turno para ganar 1 de fuerza (EL MAXIMO SON 5))");
    }

    public void turno(ArrayList<Personaje> enemigos) {
        mostrarObjetivo(enemigos);
        System.out.println("Elige objetivo");
        int index = sc.nextInt();
        Personaje objetivo = enemigos.get(index);
        getCooldowns();
        int habilidad;
        System.out.println("Que quieres hacer?");
        habilidad = sc.nextInt();
        switch (habilidad) {
            case 1:
                atacar(objetivo);
                break;
            case 2:
                entrenar();
                break;
        }
    }
}
