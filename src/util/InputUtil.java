package util;

import java.nio.channels.ScatteringByteChannel;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputUtil {
    private static final Scanner scan = new Scanner(System.in);

    public static int leerInt(){
        while(true){
            try{
                System.out.print("> ");
                int op = Integer.parseInt(scan.next().trim());
                scan.nextLine();  //para liberar el buffer si anteriormente se había usado nextInt()
                return op;
            } catch (NumberFormatException e){
                System.out.println("Error: Ingrese un número válido");
                System.out.println(e);
            }
        }
    }

    public static String leerString(String mensaje) {
        System.out.print(mensaje);
        String nombre = scan.nextLine().trim();
        return nombre;
    }
}
