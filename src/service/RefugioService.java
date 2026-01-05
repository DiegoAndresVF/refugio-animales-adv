package service;

import interfaces.Adoptable;
import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import util.InputUtil;

public class RefugioService {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Mascota> mascotas = new ArrayList<>();
    //private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== REFUGIO ANIMAL ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Registrar mascota");
            System.out.println("3) Ver clientes y mascotas");
            System.out.println("4) Adoptar mascota");
            System.out.println("0) Salir");

            int op = InputUtil.leerInt();

            switch (op) {
                case 1 -> crearCliente();
                case 2 -> registrarMascota();
                case 3 -> mostrarDatos();
                case 4 -> adoptarMascota();
                case 0 -> salir = true;
                default -> System.out.println("Opción inválida");
            }
        }
    }

    public void crearCliente(){
        String nombre = InputUtil.leerString("Ingrese nombre de cliente: ");
        Cliente cliente = new Cliente(nombre);
        clientes.add(cliente);
    }

    public void mostrarDatos(){
        System.out.println("--- Clientes ---");
        for(Cliente cli : clientes){
            System.out.println("Cliente: " + cli.getNombre());
        }
        System.out.println("--- Mascotas ---");
        for(Mascota mascot : mascotas){
            System.out.print(mascot.getClass().getSimpleName() + ": ");    //obtiene el nombre de la clase
            mascot.mostrarInfo();
            if(mascot instanceof Gato){
                Gato cat = (Gato)mascot;    //casting de mascot(tipo Mascota) a tipo Gato para poder usar su método
                System.out.println(" | " + cat.datosAdopcion());
            }else if(mascot instanceof Perro dog){      //otra forma de hacerlo, más simple y nueva
                System.out.println(" | " + dog.datosAdopcion());
            }
        }
    }

    public void registrarMascota(){
        System.out.println("---Seleccione tipo de mascota---");
        System.out.println("1. Perro");
        System.out.println("2. Gato");
        int optipo = InputUtil.leerInt();

        switch (optipo){
            case 1 -> {
                String nombre = InputUtil.leerString("Nombre del perro: ");
                System.out.print("Edad de la mascota: ");
                int edad = InputUtil.leerInt();
                Perro perro = new Perro(nombre,edad);
                mascotas.add(perro);
            }
            case 2 ->{
                String nombre = InputUtil.leerString("Nombre del gato: ");
                System.out.print("Edad de la mascota: ");
                int edad = InputUtil.leerInt();
                Gato gato = new Gato(nombre,edad);
                mascotas.add(gato);
            }
            default -> System.out.println("Opción inválida");
        }
    }

    public void adoptarMascota(){
        String nombre = InputUtil.leerString("Ingrese nombre de cliente: ").toLowerCase();
        for(Cliente cli : clientes){
            if(nombre.equals(cli.getNombre().toLowerCase())){
                //Lista de mascotas para adoptar:
                System.out.println("- Mascotas disponibles: ");
                for(Mascota m : mascotas){
                    if(m.getEstado()){
                        System.out.print(m.getClass().getSimpleName() + ": ");    //obtiene el nombre de la clase
                        m.mostrarInfo();
                        System.out.println("");     //para salto de línea
                    }
                }
                nombre = InputUtil.leerString("Ingrese nombre del animal: ");
                for(Mascota ma : mascotas){
                    if (nombre.equals(ma.getNombre().toLowerCase())){
                        cli.agregarMascota(ma);
                        Adoptable ado = (Adoptable)ma;
                        ado.adoptable(false);
                    }
                }
                System.out.println("El cliente " + cli.getNombre() + " tiene como mascota a: ");
                for(Mascota mas : cli.getMascotas()){
                    System.out.println(mas.getNombre());
                }
                return;     //para salir del métödo
            }
        }
        System.out.println("No se encontró el cliente");
    }
}

