
//Escribe un método que reciba por parámetro dos rutas correspondientes a un archivo de origen
// y a otro de destino y que copie el archivo de origen al de destino.
// La ruta de destino puede corresponder a un archivo o a un directorio.
// En el primer caso, el archivo se creará en el directorio especificado manteniendo su nombre.
// En el segundo, se tomará como nombre del archivo copia el que especifique su ruta.
// Además, el método recibirá un tercer parámetro que actuará de bandera,
//  para el caso en que el archivo especificado como destino exista previamente.
//  Si la bandera es cierta, el archivo existente se sobreescribirá con la copia.
//  En caso contrario, la operación de copia terminará.
// El método generará una excepción si la bandera de reemplazo vale false y el archivo de destino existe.



import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

        public class practica10 {

            public static void copiarArchivo(String origen, String destino, boolean reemplazar)
                    throws IOException {

                File archivoOrigen = new File(origen);
                File archivoDestino = new File(destino);

                if (!archivoOrigen.exists() || !archivoOrigen.isFile()) {
                    throw new IOException("El archivo de origen no existe");
                }

                if (archivoDestino.isDirectory()) {
                    archivoDestino = new File(archivoDestino, archivoOrigen.getName());
                }

                if (archivoDestino.exists() && !reemplazar) {
                    throw new IOException("El archivo de destino ya existe");
                }

                if (reemplazar) {
                    Files.copy(
                            archivoOrigen.toPath(),
                            archivoDestino.toPath(),
                            StandardCopyOption.REPLACE_EXISTING
                    );
                } else {
                    Files.copy(
                            archivoOrigen.toPath(),
                            archivoDestino.toPath()
                    );
                }

                System.out.println("Archivo copiado correctamente");
            }


            public static void main(String[] args) {

                try {
                    copiarArchivo("archivo.txt", "copias/", false);

                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }

            }

        }