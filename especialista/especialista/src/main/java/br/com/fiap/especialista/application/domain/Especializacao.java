package br.com.fiap.especialista.application.domain;

public class Especializacao {
    private final String idEspecializacao;
    private final Mercado tipo;
    private final String area;

    public Especializacao(EspecializacaoBuilder builder) {
        this.idEspecializacao = builder.idEspecializacao;
        this.tipo = builder.tipo;
        this.area = builder.area;
    }

    public String getIdEspecializacao() {
        return idEspecializacao;
    }

    public String getTipo() {
        return tipo;
    }

    public String getArea() {
        return area;
    }

    public static class EspecializacaoBuilder {
        private String idEspecializacao;
        private String tipo;
        private String area;

        public EspecializacaoBuilder withIdEspecializacao(String idEspecializacao){
            this.idEspecializacao = idEspecializacao;
            return this;
        }

        public EspecializacaoBuilder withTipo(String tipo){
            this.tipo = tipo;
            return this;
        }

        public EspecializacaoBuilder withArea(String area){
            this.area = area;
            return this;
        }

        public Especializacao build(){
            return new Especializacao(this);
        }
    }
}
