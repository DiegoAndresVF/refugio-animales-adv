package model;

public abstract class Mascota {
    protected String nombre;
    protected int edad;
    protected boolean esAdoptable;

    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.esAdoptable = true;
    }

    public String getNombre(){
        return nombre;
    }

    public boolean getEstado(){
        return esAdoptable;
    }

    public abstract void hacerSonido();

    public void mostrarInfo() {
        System.out.print(nombre + " | Edad: " + edad);
    }
}