package com.mnfranca.algatransito.domain.service;

import com.mnfranca.algatransito.domain.exception.BusinessException;
import com.mnfranca.algatransito.domain.model.Proprietario;
import com.mnfranca.algatransito.domain.repository.ProprietarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class RegistroProprietarioService {

    private final ProprietarioRepository proprietarioRepository;

    public Proprietario buscar(Long proprietarioId) {
        return proprietarioRepository.findById(proprietarioId)
                .orElseThrow(() -> new BusinessException("Proprietário não encontrado."));
    }

    @Transactional
    public Proprietario salvar(Proprietario proprietario) {
        boolean emailEmUso = proprietarioRepository.findByEmail(proprietario.getEmail())
                .filter(p -> !p.equals(proprietario))
                .isPresent();

        if (emailEmUso) {
            throw new BusinessException("Já existe um proprietário cadastro com este e-mail.");
        }

        return proprietarioRepository.save(proprietario);
    }

    @Transactional
    public void excluir(Long id) {
        proprietarioRepository.deleteById(id);
    }

}
