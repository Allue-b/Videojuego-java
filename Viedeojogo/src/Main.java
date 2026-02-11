import controller.Batalla;
import model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        /*
        Mago m1=new Mago("Mago1", TipoMagia.blanco);
        Clerigo c1=new Clerigo("Clerigo1");
        Soldado s1=new Soldado("Soldado1");
        Arquero a1=new Arquero("Arquero1");
        Guerrero g1=new Guerrero("Guerrero1");
        ArrayList<Personaje>equipo1=new ArrayList<>();
        equipo1.add(m1);
        equipo1.add(c1);
        equipo1.add(s1);
        equipo1.add(a1);
        equipo1.add(g1);

        Mago m2=new Mago("Mago2", TipoMagia.blanco);
        Clerigo c2=new Clerigo("Clerigo2");
        Soldado s2=new Soldado("Soldado2");
        Arquero a2=new Arquero("Arquero2");
        Guerrero g2=new Guerrero("Guerrero2");
        ArrayList<Personaje>equipo2=new ArrayList<>();
        equipo2.add(m2);
        equipo2.add(c2);
        equipo2.add(s2);
        equipo2.add(a2);
        equipo2.add(g2);



 */
        Batalla b=new Batalla();
        b.crearequipos();
        b.pelear();
        /*
        do {
            System.out.println("Le toca al equipo 1");
            for (Personaje p : equipo1) {
                p.mostrarInfo();
            }
            System.out.println("""
                    =================================
                       ¿CON QUÉ PERSONAJE ACTUAR?
                    =================================
                     1️⃣  Mago
                     2️⃣  Clérigo
                     3️⃣  Soldado
                     4️⃣  Arquero
                     5️⃣  Guerrero
                    =================================
                    """);
            int op = sc.nextInt();
            switch (op) {
                case 1:
                    for (Personaje p : equipo1) {
                        if (p instanceof Mago) {
                            ((Mago) p).turno(equipo2, equipo1);
                        }
                    }
                    break;
                case 2:
                    for (Personaje p : equipo1){
                        if (p instanceof Clerigo){
                            ((Clerigo) p).turno( equipo1);
                        }
                    }
                    break;
                case 3:
                    for (Personaje p : equipo1){
                        if (p instanceof Soldado){
                            ((Soldado) p).turno(equipo2, equipo1);
                        }
                    }
                    break;
                case 4:
                    for (Personaje p : equipo1){
                        if (p instanceof Arquero){
                            ((Arquero) p).turno(equipo2);
                        }
                    }
                    break;
                case 5:
                    for (Personaje p : equipo1){
                        if (p instanceof Guerrero){
                            ((Guerrero) p).turno(equipo2);
                        }
                    }
                    break;
            }
            System.out.println("""
                    =================================================
                    =================================================
                    """);
            System.out.println("Le toca al equipo 2");
            for (Personaje p : equipo2) {
                p.mostrarInfo();
            }
            System.out.println("""
                    =================================
                       ¿CON QUÉ PERSONAJE ACTUAR?
                    =================================
                     1️⃣  Mago
                     2️⃣  Clérigo
                     3️⃣  Soldado
                     4️⃣  Arquero
                     5️⃣  Guerrero
                    =================================
                    """);
            op = sc.nextInt();
            switch (op) {
                case 1:
                    for (Personaje p : equipo1) {
                        if (p instanceof Mago) {
                            ((Mago) p).turno(equipo1, equipo2);
                        }
                    }
                    break;
                case 2:
                    for (Personaje p : equipo1){
                        if (p instanceof Clerigo){
                            ((Clerigo) p).turno( equipo2);
                        }
                    }
                    break;
                case 3:
                    for (Personaje p : equipo1){
                        if (p instanceof Soldado){
                            ((Soldado) p).turno(equipo1,equipo2);
                        }
                    }
                    break;
                case 4:
                    for (Personaje p : equipo1){
                        if (p instanceof Arquero){
                            ((Arquero) p).turno(equipo1);
                        }
                    }
                    break;
                case 5:
                    for (Personaje p : equipo1){
                        if (p instanceof Guerrero){
                            ((Guerrero) p).turno(equipo1);
                        }
                    }
                    break;
            }


        } while (!b.equipoVivo(equipo1) || !b.equipoVivo(equipo2));

 */
    }
}
