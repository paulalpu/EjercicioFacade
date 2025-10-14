package client;

import facade.Facade;
import subsystem.FileWriter;

public class Client {
    public static void main(String[] args) {
        String filePath = "test.txt";
        String originalContent = "¡Hola, patrón Facade en Java!";

        // Escribir contenido original en el archivo
        FileWriter writer = new FileWriter();
        writer.write(filePath, originalContent);
        System.out.println("Contenido original escrito en el archivo.");

        // Usa la fachada para cifrar y descifrar
        Facade facade = Facade.getInstance();

        facade.encryptFile(filePath);
        facade.decryptFile(filePath);
    }
}

