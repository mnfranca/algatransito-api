package com.mnfranca.algatransito.api.controller;

import com.mnfranca.algatransito.api.assembler.AutuacaoAssembler;
import com.mnfranca.algatransito.api.assembler.VeiculoAssembler;
import com.mnfranca.algatransito.api.model.input.AutuacaoInput;
import com.mnfranca.algatransito.api.model.input.VeiculoInput;
import com.mnfranca.algatransito.api.model.output.AutuacaoOutput;
import com.mnfranca.algatransito.api.model.output.VeiculoOutput;
import com.mnfranca.algatransito.domain.model.Autuacao;
import com.mnfranca.algatransito.domain.model.Proprietario;
import com.mnfranca.algatransito.domain.model.Veiculo;
import com.mnfranca.algatransito.domain.repository.VeiculoRepository;
import com.mnfranca.algatransito.domain.service.RegistroAutuacaoService;
import com.mnfranca.algatransito.domain.service.RegistroVeiculoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/veiculos/{veiculoId}/autuacoes")
public class AutuacaoController {

    private final AutuacaoAssembler autuacaoAssembler;
    private final RegistroAutuacaoService registroAutuacaoService;
    private final RegistroVeiculoService registroVeiculoService;

    @GetMapping
    public List<AutuacaoOutput> listar(@PathVariable Long veiculoId) {
        Veiculo veiculo = registroVeiculoService.buscar(veiculoId);
        return autuacaoAssembler.toCollectionDTO(veiculo.getAutuacoes());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AutuacaoOutput registrar(@PathVariable Long veiculoId, @Valid @RequestBody AutuacaoInput autuacaoInput) {
        Autuacao novaAutuacao = autuacaoAssembler.toEntity(autuacaoInput);
        Autuacao autuacaoRegistrada = registroAutuacaoService.registrar(veiculoId, novaAutuacao);

        return autuacaoAssembler.toDTO(autuacaoRegistrada);
    }

}
