package br.com.fiap.especialista.application.domain;

public class DefaultAddressFactory implements AddressFactory {
    @Override
    public Address novoAddress(String cep, String codigoMunicipio, String logradouro, String complemento, String bairro, String localidade, String estado, String uf) {
        return new Address.AddressBuilder()
                .withCEP(cep)
                .withCodigoMunicipao(codigoMunicipio)
                .withLogradouro(logradouro)
                .withComplemento(complemento)
                .withBairro(bairro)
                .withLocalidade(localidade)
                .withEstado(estado)
                .withUF(uf)
                .build();
    }
}
