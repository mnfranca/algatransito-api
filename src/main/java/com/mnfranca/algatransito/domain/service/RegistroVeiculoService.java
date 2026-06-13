package com.mnfranca.algatransito.domain.service;

import com.mnfranca.algatransito.domain.exception.BusinessException;
import com.mnfranca.algatransito.domain.exception.EntityNotFoundException;
import com.mnfranca.algatransito.domain.model.Proprietario;
import com.mnfranca.algatransito.domain.model.StatusVeiculo;
import com.mnfranca.algatransito.domain.model.Veiculo;
import com.mnfranca.algatransito.domain.repository.VeiculoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@AllArgsConstructor
@Service
public class RegistroVeiculoService {

    private final VeiculoRepository veiculoRepository;

    private final RegistroProprietarioService registroProprietarioService;

    public Veiculo buscar(Long veiculoId) {
        return veiculoRepository.findById(veiculoId)
                .orElseThrow(() -> new EntityNotFoundException("Veículo não encontrado."));
    }

    @Transactional
    public Veiculo cadastrar(Veiculo novoVeiculo) {
        if (novoVeiculo.getId() != null) {
            throw new BusinessException("Veículo a ser cadastrado não deve possuir um valor para o campo ID");
        }

        boolean placaEmUso = veiculoRepository.findByPlaca(novoVeiculo.getPlaca())
                .filter(v -> !v.equals(novoVeiculo))
                .isPresent();

        if (placaEmUso) {
            throw new BusinessException("Já existe um veículo cadastrado com esta placa.");
        }

        Proprietario proprietario = registroProprietarioService.buscar(novoVeiculo.getProprietario().getId());

        novoVeiculo.setProprietario(proprietario);
        novoVeiculo.setStatus(StatusVeiculo.REGULAR);
        novoVeiculo.setDataCadastro(OffsetDateTime.now());

        return veiculoRepository.save(novoVeiculo);
    }

}
