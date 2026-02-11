package model;

import java.util.ArrayList;

public abstract class Personaje {
    private String nombre;
    private int vida, rango;
    private boolean vivo;

    public Personaje(String nombre) {
        this.nombre = nombre;
        this.vida = 100;
        this.rango = 0;
        this.vivo = true;
    }

    public Personaje() {
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getRango() {
        return rango;
    }

    public void setRango(int rango) {
        this.rango = rango;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public void recibirDanio(int n){
        if (vivo){
            setVida(getVida()-n);
            if (getVida()<1){
                System.out.printf("Oh no %s se ha Muerto tragicamente entre terribles sufriminetos\n",getNombre());
                setVivo(false);
                setVida(0);
            }
        }
    }

    public void curarse(int n){
        if(vivo){
            setVida(getVida()+n);
            if (getVida()>100){
                setVida(100);
            }
        }else System.out.println("Este objetivo esta muerto");
    }

    public void revivir(){
        if (!vivo){
            setVida(100);
        }
    }

    public void mostrarInfo(){
        System.out.println("___________________________________________________________________");
        System.out.println("Nombre = " + nombre);
        System.out.println("Vida = " + vida);
        System.out.println("Rango = " + rango);


    }

    public abstract void getCooldowns();

    public void mostrarObjetivo(ArrayList<Personaje> ejemplo){
        System.out.println("Selecciona objetivo:");
        for (int i = 0; i < ejemplo.size(); i++) {
            Personaje p = ejemplo.get(i);
            System.out.println(i + " - " + p.getNombre() + " ---> hp:(" + p.getVida()+")");
        }
    }

}
