package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Soldado extends Personaje implements Sanador, Ofensivo {

    private int recuperar;
    Scanner sc = new Scanner(System.in);

    public Soldado(String nombre ) {
        super(nombre);
        this.recuperar = 2;
    }

    public Soldado() {
    }

    public int getRecuperar() {
        return recuperar;
    }

    public void setRecuperar(int recuperar) {
        this.recuperar = recuperar;
    }

    public void atacar(Personaje p) {
        int n = (int) (Math.random() * 11) + 20;
        p.recibirDanio(n);
        System.out.printf("El Soldado ha atacado con %d puntos de ataque a %s\n", n, p.getNombre());
    }

    public void sanar(Personaje p) {
        p.curarse(20);
        recibirDanio((int) (0.1 * getVida()));
        System.out.printf("El Soldado cura a %s a cambio de recibir %d puntos de daño\n", p.getNombre(), (int) (0.1 * getVida()));
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("recuperar = " + recuperar);
        System.out.println("___________________________________________________________________");
    }

    @Override
    public void getCooldowns() {
        System.out.println("El Soldado puede: ");
        System.out.println("1-Atacar (Ataca a un enemigo inflingiendo entre 10 y 30 de daño)");
        System.out.println("2-Curar (Sana a un aliado con 20 pv pero recibe daño igual al 10% de su vida )");
    }

    public void turno(ArrayList<Personaje> enemigos, ArrayList<Personaje> aliados) {

        System.out.println("Vas a atacar(1) o a defender(2)");
        int intencion = sc.nextInt();

        switch (intencion) {
            case 1:
                mostrarObjetivo(enemigos);
                System.out.println("Elige objetivo");
                int index = sc.nextInt();
                Personaje objetivo = enemigos.get(index);
                getCooldowns();
                int habilidad;
                do {
                    System.out.println("Que quieres hacer?");
                    habilidad = sc.nextInt();
                    switch (habilidad) {
                        case 1:
                            atacar(objetivo);

                            break;
                        case 2:
                            System.out.println("Error, has elegido atacar");
                            break;

                    }
                } while (habilidad != 1);
                break;
            case 2:
                mostrarObjetivo(aliados);
                System.out.println("Elige objetivo");
                index = sc.nextInt();
                objetivo = aliados.get(index);
                getCooldowns();
                do {
                    System.out.println("Que quieres hacer?");
                    habilidad = sc.nextInt();
                    switch (habilidad) {
                        case 1:
                            System.out.println("Error, has elegido sanar");
                            break;
                        case 2:
                            sanar(objetivo);
                            break;
                    }
                } while (habilidad != 2 );
                break;
        }
    }
}
