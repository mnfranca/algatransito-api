package com.mnfranca.algatransito.api.controller;

import com.mnfranca.algatransito.api.assembler.VeiculoAssembler;
import com.mnfranca.algatransito.api.model.input.VeiculoInput;
import com.mnfranca.algatransito.api.model.output.VeiculoOutput;
import com.mnfranca.algatransito.domain.model.Veiculo;
import com.mnfranca.algatransito.domain.repository.VeiculoRepository;
import com.mnfranca.algatransito.domain.service.ApreensaoVeiculoService;
import com.mnfranca.algatransito.domain.service.RegistroVeiculoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final RegistroVeiculoService registroVeiculoService;
    private final VeiculoRepository veiculoRepository;
    private final VeiculoAssembler veiculoAssembler;
    private final ApreensaoVeiculoService apreensaoVeiculoService;

    @GetMapping
    public List<VeiculoOutput> listar() {
        return veiculoAssembler.toCollectionDTO(veiculoRepository.findAll());
    }

    @GetMapping("/{veiculoId}")
    public ResponseEntity<VeiculoOutput> buscar(@PathVariable Long veiculoId) {
        return veiculoRepository.findById(veiculoId)
                .map(veiculoAssembler::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoOutput cadastrar(@Valid @RequestBody VeiculoInput veiculo) {
        Veiculo novoVeiculo = veiculoAssembler.toEntity(veiculo);
        Veiculo veiculoCadastrado = registroVeiculoService.cadastrar(novoVeiculo);

        return veiculoAssembler.toDTO(novoVeiculo);
    }

    @PutMapping("/{veiculoId}/apreensao")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apreender(@PathVariable Long veiculoId) {
        apreensaoVeiculoService.apreender(veiculoId);
    }

    @DeleteMapping("/{veiculoId}/apreensao")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerApreensao(@PathVariable Long veiculoId) {
        apreensaoVeiculoService.removerApreensao(veiculoId);
    }

}
