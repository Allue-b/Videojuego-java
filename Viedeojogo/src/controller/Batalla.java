package controller;

import model.*;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public final class Batalla {

    Scanner sc = new Scanner(System.in);
    private final ArrayList<Personaje> equipo1;
    private final ArrayList<Personaje> equipo2;


    public Batalla(ArrayList<Personaje> equipo1, ArrayList<Personaje> equipo2) {
        this.equipo1 = equipo1;
        this.equipo2 = equipo2;
    }

    public Batalla() {
        equipo1=new ArrayList<>();
        equipo2=new ArrayList<>();
    }

    public void crearequipos(){
        System.out.println("Normas de los equipos:");
        System.out.println("- Los equipos cuentas con 5 personajes");
        System.out.println("- Solo se puede tener 1 personaje de cada tipo en la partida");
        System.out.println("- El jugador 1 siempre hace primero el equipo ");
        System.out.println(" ");
        System.out.println("=======================================");
        System.out.println(" ");
        System.out.println("Creando el equipo 1 : ");
        System.out.println("MAGO:");
        System.out.println("Nombre del mago?");
        String nombre=sc.next();
        System.out.println("Tipo de magia:\n1-Blanca\n2-Negra");
        int tipo=sc.nextInt();
        Mago m1=new Mago(nombre,tipo);
        System.out.println("--------");
        System.out.println("Nombre del clerigo?");
        nombre=sc.next();
        Clerigo c1=new Clerigo(nombre);
        System.out.println("--------");
        System.out.println("Nombre del Soldado?");
        nombre=sc.next();
        Soldado s1=new Soldado(nombre);
        System.out.println("--------");
        System.out.println("Nombre del Arquero?");
        nombre=sc.next();
        Arquero a1=new Arquero(nombre);
        System.out.println("--------");
        System.out.println("Nombre del Guerrero?");
        nombre=sc.next();
        Guerrero g1=new Guerrero(nombre);System.out.println(" ");
        equipo1.add(m1);
        equipo1.add(c1);
        equipo1.add(s1);
        equipo1.add(a1);
        equipo1.add(g1);
        System.out.println("=======================================");
        System.out.println(" ");
        System.out.println("Creando el equipo 2 : ");
        System.out.println("MAGO:");
        System.out.println("Nombre del mago?");
        String nombre1=sc.next();
        System.out.println("Tipo de magia:\n1-Blanca\n2-Negra");
        int tipo1=sc.nextInt();
        Mago m2=new Mago(nombre,tipo);
        System.out.println("--------");
        System.out.println("Nombre del clerigo?");
        nombre=sc.next();
        Clerigo c2=new Clerigo(nombre);
        System.out.println("--------");
        System.out.println("Nombre del Soldado?");
        nombre=sc.next();
        Soldado s2=new Soldado(nombre);
        System.out.println("--------");
        System.out.println("Nombre del Arquero?");
        nombre=sc.next();
        Arquero a2=new Arquero(nombre);
        System.out.println("--------");
        System.out.println("Nombre del Guerrero?");
        nombre=sc.next();
        Guerrero g2=new Guerrero(nombre);
        equipo2.add(m2);
        equipo2.add(c2);
        equipo2.add(s2);
        equipo2.add(a2);
        equipo2.add(g2);
    }
    public void pelear(){


            System.out.println("""
            ╔══════════════════════════════════════════════╗
            ║           ⚔️  COMIENZA LA BATALLA ⚔️        ║
            ╚══════════════════════════════════════════════╝
            """);

            System.out.println("""
            ┌──────────────────────────────┐
            │          🟥 EQUIPO 1         │
            └──────────────────────────────┘
            """);

            for (Personaje p : equipo1) {
                System.out.println("  ▶ " + p.getClass().getSimpleName() + " - " + p.getNombre());
            }

            System.out.println("""
            
            ┌──────────────────────────────┐
            │         🟦 EQUIPO 2          │
            └──────────────────────────────┘
            """);

            for (Personaje p : equipo2) {
                System.out.println("  ▶ " + p.getClass().getSimpleName() + " - " + p.getNombre());
            }

            System.out.println("""
            
            ═══════════════════════════════════════════════
                     🔥 ¡QUE EMPIECE EL COMBATE! 🔥
            ═══════════════════════════════════════════════
            """);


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
                    for (Personaje p : equipo2) {
                        if (p instanceof Mago) {
                            ((Mago) p).turno(equipo1, equipo2);
                        }
                    }
                    break;
                case 2:
                    for (Personaje p : equipo2){
                        if (p instanceof Clerigo){
                            ((Clerigo) p).turno( equipo2);
                        }
                    }
                    break;
                case 3:
                    for (Personaje p : equipo2){
                        if (p instanceof Soldado){
                            ((Soldado) p).turno(equipo1,equipo2);
                        }
                    }
                    break;
                case 4:
                    for (Personaje p : equipo2){
                        if (p instanceof Arquero){
                            ((Arquero) p).turno(equipo1);
                        }
                    }
                    break;
                case 5:
                    for (Personaje p : equipo2){
                        if (p instanceof Guerrero){
                            ((Guerrero) p).turno(equipo1);
                        }
                    }
                    break;
            }


        } while (!equipoVivo(equipo1) || !equipoVivo(equipo2));
    }

    public boolean equipoVivo(ArrayList<Personaje> p) {

        return !p.stream().allMatch(Personaje::isVivo);
    }



}
