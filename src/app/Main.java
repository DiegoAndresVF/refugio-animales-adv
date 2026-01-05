package app;

import service.RefugioService;


public class Main {
    public static void main(String[] args) {
        //Creación de instancia del servicio
        RefugioService refugser = new RefugioService();

        //Inicio de la aplicación
        System.out.println("Bienvenido al Sistema de Refugio Animal!");
        refugser.iniciar();

        System.out.println("Programa finalizado. Hasta pronto!");
    }
}
