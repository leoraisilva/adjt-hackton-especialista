package br.com.fiap.especialista.infra.addapter.outbound.persistent.entity;

import br.com.fiap.especialista.application.domain.Tipo;
import jakarta.persistence.*;

@Entity
@Table(name = "especializacao_tb")
public class EspecializacaoEntity {
    @Id
    @Column(name = "id_especializacao")
    private String idEspecializacao;
    @Column(name = "tipo")
    private String tipo;
    @Column(name = "area")
    private String area;

    public EspecializacaoEntity(String idEspecializacao, String tipo, String area) {
        this.idEspecializacao = idEspecializacao;
        this.tipo = tipo;
        this.area = area;
    }

    public EspecializacaoEntity() {}

    public String getIdEspecializacao() {
        return idEspecializacao;
    }

    public void setIdEspecializacao(String idEspecializacao) {
        this.idEspecializacao = idEspecializacao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
