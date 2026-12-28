package registropressao.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArquivoMedicoes {

    // Constante: nome do arquivo (fica na pasta do projeto)
    private static final String CAMINHO = "medicoes.csv";

    // Grava uma medição no final do arquivo.
    // Esse método não trata o erro, ele avisa que pode falhar.
    // Classe do 'model' não abre janela (JOptionPane é na 'tela').
    public static void salvar(Medicao medicao) throws IOException {
        // Arquivo ainda não existe? -> Primeira medição: precisa de cabeçalho
        boolean arquivoNovo = !new File(CAMINHO).exists();

        // try-with-resources -> Fecha o arquivo sozinho no fim do bloco, mesmo se der erro
        // Substitui o uso do close()
        try (FileWriter writer = new FileWriter(CAMINHO, true)) {
            if (arquivoNovo) {
                writer.write("data;hora;sistolica;diastolica;estresse\n");
            }
            String linha = medicao.getData() + ";"
                    + medicao.getHora() + ";"
                    + medicao.getSistolica() + ";"
                    + medicao.getDiastolica() + ";"
                    + medicao.isEstresse() + "\n"; // Uma medição por linha
            writer.write(linha);
        }
    }

    /*
     * Lê o arquivo inteiro e devolve todas as medições numa lista.
     * A lista é criada AQUI (variável local), só para entregar o resultado à tela.
     * Ela não é um atributo static como na atv3, porque quem guarda os dados é o arquivo.
     */
    public static List<Medicao> listar() throws IOException {
        List<Medicao> medicoes = new ArrayList<>();

        // Primeiro uso do programa: o arquivo ainda não existe.
        // Em vez de deixar dar FileNotFoundException, devolvo a lista vazia (tabela vazia).
        File arquivo = new File(CAMINHO);
        if (!arquivo.exists()) {
            return medicoes;
        }

        // FileReader abre o arquivo; BufferedReader permite ler LINHA POR LINHA (aula 07).
        // Try-with-resources: o arquivo é fechado sozinho no final.
        try (BufferedReader leitor = new BufferedReader(new FileReader(arquivo))) {
            leitor.readLine(); // lê a 1ª linha e descarta: é o cabeçalho, não uma medição

            String linha;
            // readLine() devolve null quando o arquivo acaba.
            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                // split(";") quebra a linha num array de String, igual ao split do Python:
                // "17/12/2026;08:30;120;80;true" -> ["17/12/2026", "08:30", "120", "80", "true"]
                String[] campos = linha.split(";");

                // Cada linha vira um objeto Medicao.
                // Tudo no arquivo é TEXTO, então converto de volta para o tipo de cada atributo.
                Medicao medicao = new Medicao();
                medicao.setData(campos[0]);
                medicao.setHora(campos[1]);
                medicao.setSistolica(Integer.parseInt(campos[2]));
                medicao.setDiastolica(Integer.parseInt(campos[3]));
                medicao.setEstresse(Boolean.parseBoolean(campos[4]));

                medicoes.add(medicao);
            }
        }
        return medicoes;
    }

}
