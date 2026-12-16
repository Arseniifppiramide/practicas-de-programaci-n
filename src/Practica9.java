//Escribe un programa que muestre los nombres de los archivos
// y los directorios que se encuentren en un directorio que se pase como argumento (args[0]).

import java.io.File;


public class Practica9 {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Debes indicar la ruta al directorio");
            return;
        }
        File directorio = new File(args[0]);

        if (!directorio.exists() || !directorio.isDirectory()) {

            System.out.println("El directorio no existe o debes crear un directorio");

        }

        File[] contenido = directorio.listFiles();

        if (contenido == null || contenido.length == 0) {
            System.out.println("El directorio está vacío.");
            return;
        }

        for (File elemento : contenido) {

            if (elemento.isDirectory()) {
                System.out.println("[DIR] " + elemento.getName());
            } else {
                System.out.println("[ARCHIVO] " + elemento.getName());
            }

        }

    }
}
