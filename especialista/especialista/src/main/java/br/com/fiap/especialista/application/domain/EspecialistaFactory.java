package br.com.fiap.especialista.application.domain;

public interface EspecialistaFactory {
    Especialista novoEspecialista(String idEspecialista, Servico tipo, String nome, Especializacao especializacao, Address endereco);
}
