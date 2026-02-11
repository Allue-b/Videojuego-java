package model;

import jdk.dynalink.StandardNamespace;

import java.util.ArrayList;
import java.util.Scanner;

public class Arquero extends Personaje implements Ofensivo {
    Scanner sc = new Scanner(System.in);
    private int flechas;

    public Arquero(String nombre) {
        super(nombre);
        this.flechas = 4;
    }

    public Arquero() {
    }

    public int getFlechas() {
        return flechas;
    }

    public void setFlechas(int flejas) {
        this.flechas = flejas;
    }

    public void atacar(Personaje p) {
        p.recibirDanio(20);
        System.out.printf("El Arquero ha atacado con 20 puntos de vida a %s\n", p.getNombre());
    }

    public void ataqueGrupo(ArrayList<Personaje> a) {
        if (flechas > 0) {
            ArrayList<Personaje> b = new ArrayList<>(3);
            for (int i = 0; i < 3; i++) {
                b.add(a.get((int) (Math.random() * 4)));
            }
            for (Personaje e : b) {
                e.recibirDanio(20);
                System.out.printf("El Arquero ha atacado con 20 de dño a %s\n", e.getNombre());
            }
            if (flechas > 0) {
                setFlechas(getFlechas() - 1);
            }
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("flechas = " + flechas);
        System.out.println("___________________________________________________________________");
    }

    @Override
    public void getCooldowns() {
        System.out.println("El Arquero puede: ");
        System.out.println("1-Atacar (Ataca a un enemigo inflingiendo 20 de daño)");
        System.out.println("2-Ataue grupal (Pierde 1 fleza(actualmente "+getFlechas()+" ) y ataca a 3 enemigos aleatorios inflingiendo 20 de daño a cada uno)");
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
                ataqueGrupo(enemigos);
                break;
        }
    }
}
