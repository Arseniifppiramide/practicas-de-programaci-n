
//Escribe un programa que muestre los nombres de los archivos y
// los directorios que se encuentren en un directorio que se pase como argumento (args[0]).

import java.io.File;

public class practica9 {

    public static void main(String[] args) {

        File directorio = new File(args[0]);
        System.out.println(args[0]);
        if (directorio.exists() && directorio.isDirectory()) {
            System.out.println("El directorio existe");
            File[] lista = directorio.listFiles();
            for (File archivo : lista) {
                System.out.println(archivo.getName());
            }
        }else {
            System.out.println("No existe el directorio");
        }


    }


}
