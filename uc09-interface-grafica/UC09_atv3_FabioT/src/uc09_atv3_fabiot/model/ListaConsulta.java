package uc09_atv3_fabiot.model;

import java.util.ArrayList;
import java.util.List;

public class ListaConsulta {

    // Declaração de variáveis
    private static final List<Consulta> lista = new ArrayList<>();

    // Métodos para acessar a lista, cadastrar e excluir consultas
    public static List<Consulta> listar() {
        return lista;
    }

    public static void cadastrar(Consulta consulta) {
        lista.add(consulta);
    }

    public static void excluir(int indice) {
        lista.remove(indice);

        /* Método para excluir consultas conforme a posição (índice).
    * O índice vem do getSelectedRow() da tabela (índice = linha selecionada).
    * Obs: a tela deve verificar antes se houve seleção de alguma linha.
    * Verifica se getSelectedRow() != -1
         */
    }
}
