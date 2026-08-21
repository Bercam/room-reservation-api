package com.example.demo.service;

import com.example.demo.dto.SalaGetResponseDto;
import com.example.demo.dto.SalaRequestDto;
import com.example.demo.dto.SalaResponseDto;
import com.example.demo.mapper.SalaMapper;
import com.example.demo.model.Instituicao;
import com.example.demo.model.Sala;
import com.example.demo.repository.InstituicaoRepository;
import com.example.demo.repository.SalaRepository;
import com.example.demo.validations.sala.postSala.ValidacaoPostSala;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaService {

    private final SalaRepository repository;

    private final InstituicaoRepository instituicaoRepository;

    private final List<ValidacaoPostSala> validacaoPostSala;

    @Transactional
    public SalaResponseDto postSala(@Valid SalaRequestDto dto) {

        Instituicao instituicao = instituicaoRepository.findById(dto.instituicao_id()).orElseThrow(RuntimeException::new);

        Sala sala = new Sala(dto.capacidade(), instituicao);

        validacaoPostSala.forEach(v -> v.validar(sala));

        repository.save(sala);

        return SalaMapper.toResponseDto(sala);
    }

    public SalaGetResponseDto getSala(Long id) {
        Sala sala = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada com id: " + id));
        return SalaMapper.toGetResponseDto(sala);
    }

    public Page<SalaGetResponseDto> getSalas(Pageable pageable) {
        return SalaMapper.toGetResponseDtoList(repository.findAll(pageable));
    }
}
