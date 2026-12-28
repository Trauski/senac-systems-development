package uc09_atv3_fabiot.model;

public class Consulta {

    // Declaração de variáveis
    private String nome, cpf, telefone;
    private int idade;
    private boolean pacienteExistente, realizada;
    private String data, observacoes;

    //Métodos para acessar e atualizar dados das variáveis
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public boolean isPacienteExistente() {
        return pacienteExistente;
    }

    public void setPacienteExistente(boolean pacienteExistente) {
        this.pacienteExistente = pacienteExistente;
    }

    public boolean isRealizada() {
        return realizada;
    }

    public void setRealizada(boolean realizada) {
        this.realizada = realizada;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

}
