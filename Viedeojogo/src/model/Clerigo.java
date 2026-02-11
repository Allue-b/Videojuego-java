package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Clerigo extends Personaje implements Sanador {

    private int revivir;
    Scanner sc = new Scanner(System.in);

    public Clerigo(String nombre) {
        super(nombre);
        this.revivir = 1;
    }

    public Clerigo() {
    }

    public int getRevivir() {
        return revivir;
    }

    public void setRevivir(int revivir) {
        this.revivir = revivir;
    }

    public void sanar(Personaje p) {
        p.curarse(70);
        System.out.printf("El Clerigo ha curado 70 puntos de vida a %s\n", p.getNombre());

    }

    public void jesusNazaret(Personaje p) {
        if (!p.isVivo()) {
            p.revivir();
            System.out.printf("El Clerigo se ha sacrificado para salvar a %s \n", p.getNombre());
            setRevivir(0);
            setVida(0);
            setVivo(false);
        }

    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("revivir = " + revivir);
        System.out.println("___________________________________________________________________");
    }

    @Override
    public void getCooldowns() {
        System.out.println("El Clerigo puede: ");
        System.out.println("1-Sanacion (Sana a un aliado por 70pv )");
        System.out.println("2-Jesus de Nazaret (Revive a un aliado caido a cambio de tu propia vida )");

    }

    public void turno(ArrayList<Personaje> aliados) {
        Personaje objetivo;
        mostrarObjetivo(aliados);
        getCooldowns();

            System.out.println("Elige objetivo");
            int index = sc.nextInt();
            objetivo = aliados.get(index);

        int habilidad;
            System.out.println("Que quieres hacer?");
            habilidad = sc.nextInt();
            switch (habilidad) {
                case 1:
                    sanar(objetivo);
                    break;
                case 2:
                    jesusNazaret(objetivo);
                    break;
            }
    }
}
