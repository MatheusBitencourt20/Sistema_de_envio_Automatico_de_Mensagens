import java.io.File;
import java.io.FileWriter;
import java.nio.charset.Charset;
import java.util.Scanner;

public class ModificarMensagem {
    public static void main (String[] args){
        // Quando recebemos e enviamos dados é sempre interessante

        // definir um mapeamento de caracteres (Charset).

        // Essa variável será utilizada tanto pelo Scanner quanto o FileWriter

        Charset charset = Charset.forName("UTF-8");

        try {

            File arquivo = new File("C:/Users/USER/Documents/Aula IA.txt");

            System.out.printf("Buscando %s\n", arquivo.getAbsolutePath());

            if (arquivo.exists() && arquivo.isFile()) {

                try (Scanner scanner = new Scanner(arquivo, charset)) {

                    File saida = new File("C:\\Users\\USER\\Documents\\Aula IA - Modificado.txt");

                    // Caso essa variável seja "true", o arquivo jamais será apagado e

                    // a informação sempre será acrescentada.

                    boolean adicionarDado = false;

                    try (FileWriter escritor = new FileWriter(saida, charset, adicionarDado)) {

                        while (scanner.hasNextLine()) {

                            // Uma operação qualquer. Nesse caso substituímos "a" por "@"

                            String linha = scanner.nextLine().replace("a", "@");

                            // Esse comando mandará nossa nova linha para o arquivo destino

                            System.out.println(linha);

                            escritor.append(linha);

                            // Quando o scanner lê a linha, ele não traz junto o caractere

                            // de nova linha (Enter). Estamos colocando ele aqui

                            escritor.append('\n');


                        }

                    }

                }

            } else {

                System.out.println("Arquivo informado não existe ou não é um arquivo");

            }

        } catch (Exception ex) {

            ex.printStackTrace();

        }
    }
}
