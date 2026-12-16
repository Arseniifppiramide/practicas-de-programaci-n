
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



import java.io.IOException;
import java.nio.file.*;

public class Practica10 {

    public static void copiarArchivo(String origen, String destino, boolean reemplazar)
            throws IOException {

        Path pOrigen = Paths.get(origen);
        Path pDestino = Paths.get(destino);

        if (!Files.isRegularFile(pOrigen)) {
            throw new IOException("El archivo de origen no existe");
        }

        if (Files.isDirectory(pDestino)) {
            pDestino = pDestino.resolve(pOrigen.getFileName());
        }

        if (Files.exists(pDestino) && !reemplazar) {
            throw new FileAlreadyExistsException(pDestino.toString());
        }

        Files.copy(pOrigen, pDestino, StandardCopyOption.REPLACE_EXISTING);
    }

    public static void main(String[] args) {
        try {
            copiarArchivo("archivo.txt", "copias/", false);
            System.out.println("Archivo copiado correctamente");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}