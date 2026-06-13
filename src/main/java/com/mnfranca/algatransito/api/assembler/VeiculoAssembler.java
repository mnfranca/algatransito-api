package com.mnfranca.algatransito.api.assembler;

import com.mnfranca.algatransito.api.model.input.VeiculoInput;
import com.mnfranca.algatransito.api.model.output.VeiculoOutput;
import com.mnfranca.algatransito.domain.model.Veiculo;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class VeiculoAssembler {

    private final ModelMapper modelMapper;

    public Veiculo toEntity(VeiculoInput dto) {
        return modelMapper.map(dto, Veiculo.class);
    }

    public VeiculoOutput toDTO(Veiculo veiculo) {
        return modelMapper.map(veiculo, VeiculoOutput.class);
    }

    public List<VeiculoOutput> toCollectionDTO(List<Veiculo> veiculos) {
        return veiculos.stream().map(this::toDTO).toList();
    }

}
