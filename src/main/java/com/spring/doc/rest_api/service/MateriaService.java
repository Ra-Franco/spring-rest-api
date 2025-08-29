package com.spring.doc.rest_api.service;

import com.spring.doc.rest_api.domain.Materia;
import com.spring.doc.rest_api.dto.materia.MateriaRequestDTO;
import com.spring.doc.rest_api.dto.materia.MateriaResponseDTO;
import com.spring.doc.rest_api.mapper.MateriaMapper;
import com.spring.doc.rest_api.repository.MateriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MateriaService {

    private final MateriaRepository materiaRepository;
    private final MateriaMapper materiaMapper;

    public MateriaService(MateriaRepository materiaRepository, MateriaMapper materiaMapper) {
        this.materiaRepository = materiaRepository;
        this.materiaMapper = materiaMapper;
    }

    public Page<MateriaResponseDTO> listAll(int page, int size, String searchTerm) {
        Pageable pageable = PageRequest.of(page, size);
        return materiaRepository.findAll(searchTerm,pageable)
                .map(materiaMapper::toResponseDto);
    }

    public MateriaResponseDTO create(MateriaRequestDTO materiaRequestDTO) {
        Materia materia = materiaMapper.requestToEntity(materiaRequestDTO);
        materiaRepository.save(materia);
        return materiaMapper.toResponseDto(materia);
    }

}
