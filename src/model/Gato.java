package model;

import interfaces.Adoptable;

public class Gato extends Mascota implements Adoptable {

    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Miau 🐱");
    }

    @Override
    public String datosAdopcion() {
        if(esAdoptable){
            return "Gato " + nombre + " disponible para adopción";
        }else if(!esAdoptable){
            return "Gato " + nombre + " YA HA SIDO ADOPTADO!";
        }else{
            return "Error desconocido";
        }
    }

    @Override
    public void adoptable(boolean estado){
        esAdoptable = estado;
    }
}

