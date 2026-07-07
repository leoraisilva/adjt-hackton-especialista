package br.com.fiap.especialista.application.domain;

public class DefaultEspecializacaoFactory implements EspecializacaoFactory {
    @Override
    public Especializacao novoEspecializacao(String idEspecializacao, String tipo, String area) {
        return new Especializacao.EspecializacaoBuilder()
                .withIdEspecializacao(idEspecializacao)
                .withTipo(tipo)
                .withArea(area)
                .build();
    }
}
