package br.com.fiap.especialista.infra.addapter.inbound.dto;

import br.com.fiap.especialista.application.domain.Address;

public record AddressDTO(String cep, String codigoMunicipio, String logradouro, String complemento, String bairro, String localidade, String estado, String uf) {
    public static Address to (AddressDTO dto) {
        return new Address.AddressBuilder()
                .withCEP(dto.cep())
                .withCodigoMunicipao(dto.codigoMunicipio())
                .withLogradouro(dto.logradouro())
                .withComplemento(dto.complemento())
                .withBairro(dto.bairro())
                .withLocalidade(dto.localidade())
                .withEstado(dto.estado())
                .withUF(dto.uf())
                .build();
    }
}
