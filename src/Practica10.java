// Escribe un método que reciba por parámetro dos rutas correspondientes a un archivo de origen y a otro de destino y que copie el archivo de origen al de destino.
// La ruta de destino puede corresponder a un archivo o a un directorio.
// En el primer caso, el archivo se creará en el directorio especificado manteniendo su nombre.
// En el segundo, se tomará como nombre del archivo copia el que especifique su ruta.
// Además, el método recibirá un tercer parámetro que actuará de bandera, para el caso en que el archivo especificado como destino exista previamente.
// Si la bandera es cierta, el archivo existente se sobreescribirá con la copia.
// En caso contrario, la operación de copia terminará.
// El método generará una excepción si la bandera de reemplazo vale false y el archivo de destino existe.

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Practica10 {


            public static void copiar(String origen, String destino, boolean reemplazar) throws IOException {
                Path rutaOrigen = Paths.get(origen);
                Path rutaDestino = Paths.get(destino);

                if (!Files.isRegularFile(rutaOrigen)) {
                    throw new NoSuchFileException(origen, null, "El origen no existe o no es un archivo");
                }

                // Si el destino es un directorio, se mantiene el nombre original
                if (Files.isDirectory(rutaDestino)) {
                    rutaDestino = rutaDestino.resolve(rutaOrigen.getFileName());
                }

                if (reemplazar) {
                    Files.copy(rutaOrigen, rutaDestino, StandardCopyOption.REPLACE_EXISTING);
                } else {
                    // Lanza FileAlreadyExistsException si el destino ya existe
                    Files.copy(rutaOrigen, rutaDestino);
                }
            }

            public static void main(String[] args) {
                if (args.length != 3) {
                    System.out.println("Uso: <origen> <destino> <true|false>");
                    return;
                }

                try {
                    copiar(args[0], args[1], Boolean.parseBoolean(args[2]));
                    System.out.println("Archivo copiado correctamente");
                } catch (IOException e) {
                    System.out.println("Error al copiar: " + e);
                }
            }
        }



