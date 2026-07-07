package br.com.fiap.especialista.application.domain;

public class DefaultEspecialistaFactory implements  EspecialistaFactory {
    @Override
    public Especialista novoEspecialista(String idEspecialista, Servico tipo, String nome, Especializacao especializacao, Address endereco) {
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(idEspecialista)
                .withTipo(tipo)
                .withNome(nome)
                .withEspecializacao(especializacao)
                .withEndereco(endereco)
                .build();
    }
}
