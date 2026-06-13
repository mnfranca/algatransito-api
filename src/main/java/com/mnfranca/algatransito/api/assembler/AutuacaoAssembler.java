package com.mnfranca.algatransito.api.assembler;

import com.mnfranca.algatransito.api.model.input.AutuacaoInput;
import com.mnfranca.algatransito.api.model.output.AutuacaoOutput;
import com.mnfranca.algatransito.domain.model.Autuacao;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class AutuacaoAssembler {

    private final ModelMapper modelMapper;

    public Autuacao toEntity(AutuacaoInput dto) {
        return modelMapper.map(dto, Autuacao.class);
    }

    public AutuacaoOutput toDTO(Autuacao autuacao) {
        return modelMapper.map(autuacao, AutuacaoOutput.class);
    }

    public List<AutuacaoOutput> toCollectionDTO(List<Autuacao> autuacoes) {
        return autuacoes.stream().map(this::toDTO).toList();
    }

}
