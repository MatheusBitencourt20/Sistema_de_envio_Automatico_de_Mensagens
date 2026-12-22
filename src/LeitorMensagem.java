import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class LeitorMensagem {
    public String carregarMensagem(String caminho) {

        try {
            Path arquivo = Path.of(caminho);

            if (!Files.exists(arquivo)) {
                System.out.println("Arquivo não encontrado!");
                return null;
            }

            String mensagem = Files.readString(
                    arquivo,
                    StandardCharsets.UTF_8
            );

            return mensagem;

        } catch (Exception e) {
            System.out.println("Erro ao ler o arquivo " + e.getMessage());
            return null;
        }
    }
}