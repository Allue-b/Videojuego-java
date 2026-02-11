package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Mago extends Personaje implements Sanador, Ofensivo {
    private TipoMagia magia;
    private int nConjuros;
    Scanner sc = new Scanner(System.in);

    public Mago(String nombre, int magia) {
        super(nombre);
        this.magia = TipoMagia.blanco.entero(magia);
        this.nConjuros = 4;
    }

    public Mago() {
    }

    public TipoMagia getMagia() {
        return magia;
    }

    public void setMagia(TipoMagia magia) {
        this.magia = magia;
    }

    public int getnConjuros() {
        return nConjuros;
    }

    public void setnConjuros(int nConjuros) {
        this.nConjuros = nConjuros;
    }

    public void sanar(Personaje p) {
        if (magia.getTipo() == 1) {
            p.curarse(100);
            System.out.printf("El Mago ha curado 100 puntos de vida a %s\n", p.getNombre());
        } else if (magia.getTipo() == 2) {
            p.curarse(50);
            System.out.printf("El Mago ha curado 50 puntos de vida a %s\n", p.getNombre());
        }
    }

    public void conjuro(ArrayList<Personaje> a) {
        if (magia.getTipo() == 1) {
            System.out.println("El mago cura a todo el equipo 25 puntos de vida");
            for (Personaje p : a) {
                p.curarse((int) (0.25 * 100));

            }
        } else if (magia.getTipo() == 2) {
            System.out.println("El mago cura a todo el equipo 15 puntos de vida");
            for (Personaje p : a) {
                p.curarse((int) (0.15 * 100));
            }
        }
    }

    public void atacar(Personaje p) {
        if (magia.getTipo() == 1) {
            p.recibirDanio(20);
            System.out.printf("El mago lanza una bola de fuego a %s inflingiendo 20 puntos de daño\n", p.getNombre());
        } else if (magia.getTipo() == 2) {
            System.out.printf("El mago lanza una bola de fuego a %s inflingiendo 30 puntos de daño\n", p.getNombre());
            p.recibirDanio(40);
        }
    }


    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("magia = " + magia);
        System.out.println("nConjuros = " + nConjuros);
        System.out.println("___________________________________________________________________");
    }

    @Override
    public void getCooldowns() {
        System.out.println("El Mago puede: ");
        System.out.println("1-Sanacion (Sana a un aliado por 100pv si es magia blanca y 50pv si es magia negra)");
        System.out.println("2-Conjuro (Sana a todo el equipo un 25% de su vida maxima si es magia blanca y un 15% si es magia negra )");
        System.out.println("3-Atacar (Hace 20 puntos de daño a un objetivo si es magia blanca y 40 puntos de daño si es magia negra)");
    }

    public void turno(ArrayList<Personaje> enemigos,ArrayList<Personaje>aliados) {

        System.out.println("Quieres  atacar(1) o defender(2)");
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
                            System.out.println("Error, has elegido atacar ");
                            break;
                        case 2:
                            System.out.println("Error, has elegido atacar");
                            break;
                        case 3:
                            atacar(objetivo);
                            break;
                    }
                } while (habilidad != 3);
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
                            sanar(objetivo);
                            break;
                        case 2:
                            conjuro(aliados);
                            break;
                        case 3:
                            System.out.println("Error, has elegido sanar");
                            break;
                    }
                } while (habilidad != 1 && habilidad != 2);
                break;
        }
    }
}
