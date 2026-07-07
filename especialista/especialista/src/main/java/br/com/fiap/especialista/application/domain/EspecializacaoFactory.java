package br.com.fiap.especialista.application.domain;

public interface EspecializacaoFactory {
    Especializacao novoEspecializacao(String idEspecializacao, String tipo, String area);
}
