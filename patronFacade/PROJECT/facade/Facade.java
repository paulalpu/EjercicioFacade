package facade;

import subsystem.FileReader;
import subsystem.FileWriter;
import subsystem.FileEncryptor;

public class Facade {
    private static Facade instance;

    private FileReader reader;
    private FileWriter writer;
    private FileEncryptor encryptor;

    private Facade() {
        reader = new FileReader();
        writer = new FileWriter();
        encryptor = new FileEncryptor();
    }

    public static Facade getInstance() {
        if (instance == null) {
            instance = new Facade();
        }
        return instance;
    }

    public void encryptFile(String filePath) {
        String content = reader.read(filePath);
        String encryptedContent = encryptor.encrypt(content);
        writer.write(filePath, encryptedContent);
        System.out.println("Archivo cifrado correctamente.");
    }

    public void decryptFile(String filePath) {
        String content = reader.read(filePath);
        String decryptedContent = encryptor.decrypt(content);
        writer.write(filePath, decryptedContent);
        System.out.println("Archivo descifrado correctamente.");
    }
}
