import java.io.File;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    File file = new File("C:\\Users\\Edilan Gomes\\Desktop\\in.txt.txt");
    Scanner sc = null;

    System.out.println("Tentando abrir: " + file.getAbsolutePath());
    System.out.println("Arquivo existe? " + file.exists());

    try {
        if (!file.exists()) {
            throw new IOException("Arquivo nao encontrado: " + file.getAbsolutePath());
        }

        sc = new Scanner(file);
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
    } catch (IOException e) {
        System.out.println("Erro: " + e.getMessage());
    } finally {
        if (sc != null) {
            sc.close();
        }
    }
}
