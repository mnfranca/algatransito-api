package com.mnfranca.algatransito.api.model.output;

import com.mnfranca.algatransito.domain.model.StatusVeiculo;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class VeiculoOutput {

    private Long id;

    private ProprietarioSimplesOutput proprietario;

    private String marca;

    private String modelo;

    private String placa;

    private StatusVeiculo status;

    private OffsetDateTime dataCadastro;

    private OffsetDateTime dataApreensao;

}
