package br.com.fiap.especialista.application.domain;

import java.time.LocalDateTime;
import java.util.List;

public class DefaultEspecialistaFactory implements  EspecialistaFactory {

    @Override
    public Especialista novoEspecialista(String idEspecialista, Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, List<LocalDateTime> listaAtendimento, long disponibilidade) {
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(idEspecialista)
                .withTipo(tipo)
                .withNome(nome)
                .withDescricao(descricao)
                .withCondicao(condicao)
                .withEspecializacao(especializacao)
                .withEndereco(endereco)
                .withInicioAtendimento(inicioAtendimento)
                .withFimAtendimento(fimAtendimento)
                .withListaAtendimento(listaAtendimento)
                .withDisponibilidade(disponibilidade)
                .build();
    }
}
