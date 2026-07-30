package br.com.fiap.especialista.infra.addapter.outbound.persistent.entity;

import br.com.fiap.especialista.application.domain.Address;
import br.com.fiap.especialista.application.domain.Especializacao;
import br.com.fiap.especialista.application.domain.Servico;
import br.com.fiap.especialista.application.domain.Status;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "especialista_tb")
public class EspecialistaEntity {
    @Id
    @Column(name = "id_especialista")
    private String idEspecialista;
    @Column(name = "tipo")
    private String tipo;
    @Column(name = "nome")
    private String nome;
    @Column(name = "descricao")
    private String descricao;
    @Column(name = "condicao")
    private String condicao;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_especializacao")
    private EspecializacaoEntity especializacao;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cep")
    private AddressEntity endereco;
    @Column(name = "inicio_atendimento")
    private LocalDateTime inicioAtendimento;
    @Column(name = "fim_atendimento")
    private LocalDateTime fimAtendimento;
    @Column(name = "lista_atendimento")
    private List<LocalDateTime> listaAtendimento;
    @Column(name = "disponibilidade")
    private long disponibilidade;

    public EspecialistaEntity(String idEspecialista, String tipo, String nome, String descricao, String condicao, EspecializacaoEntity especializacao, AddressEntity endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, List<LocalDateTime> listaAtendimento, long disponibilidade) {
        this.idEspecialista = idEspecialista;
        this.tipo = tipo;
        this.nome = nome;
        this.descricao = descricao;
        this.condicao = condicao;
        this.especializacao = especializacao;
        this.endereco = endereco;
        this.inicioAtendimento = inicioAtendimento;
        this.fimAtendimento = fimAtendimento;
        this.listaAtendimento = listaAtendimento;
        this.disponibilidade = disponibilidade;
    }

    public EspecialistaEntity() {}

    public String getIdEspecialista() {
        return idEspecialista;
    }

    public void setIdEspecialista(String idEspecialista) {
        this.idEspecialista = idEspecialista;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCondicao() {
        return condicao;
    }

    public void setCondicao(String condicao) {
        this.condicao = condicao;
    }

    public EspecializacaoEntity getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(EspecializacaoEntity especializacao) {
        this.especializacao = especializacao;
    }

    public AddressEntity getEndereco() {
        return endereco;
    }

    public void setEndereco(AddressEntity endereco) {
        this.endereco = endereco;
    }

    public LocalDateTime getInicioAtendimento() {
        return inicioAtendimento;
    }

    public void setInicioAtendimento(LocalDateTime inicioAtendimento) {
        this.inicioAtendimento = inicioAtendimento;
    }

    public LocalDateTime getFimAtendimento() {
        return fimAtendimento;
    }

    public void setFimAtendimento(LocalDateTime fimAtendimento) {
        this.fimAtendimento = fimAtendimento;
    }

    public List<LocalDateTime> getListaAtendimento() {
        return listaAtendimento;
    }

    public void setListaAtendimento(List<LocalDateTime> listaAtendimento) {
        this.listaAtendimento = listaAtendimento;
    }

    public long getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(long disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
}
