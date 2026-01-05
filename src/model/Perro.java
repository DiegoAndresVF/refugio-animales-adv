package model;

import interfaces.Adoptable;
import interfaces.Entrenable;

public class Perro extends Mascota implements Adoptable, Entrenable {

    public Perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau 🐶");
    }

    @Override
    public String datosAdopcion() {
        if(esAdoptable){
            return "Perro " + nombre + " disponible para adopción";
        }else if(!esAdoptable){
            return "Perro " + nombre + " YA HA SIDO ADOPTADO!";
        }else{
            return "Error desconocido";
        }
    }

    @Override
    public void entrenar() {
        System.out.println(nombre + " ha sido entrenado 🐾");
    }

    @Override
    public void adoptable(boolean estado){
        esAdoptable = estado;
    }
}
