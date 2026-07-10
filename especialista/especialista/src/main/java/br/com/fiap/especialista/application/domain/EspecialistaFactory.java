package br.com.fiap.especialista.application.domain;

public interface EspecialistaFactory {
    Especialista novoEspecialista(String idEspecialista, Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco);
}
