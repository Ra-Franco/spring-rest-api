package com.spring.doc.rest_api.mapper;

import com.spring.doc.rest_api.domain.Materia;
import com.spring.doc.rest_api.dto.materia.MateriaRequestDTO;
import com.spring.doc.rest_api.dto.materia.MateriaResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MateriaMapper {
    //DTO -> Entity
    Materia responseToEntity(MateriaResponseDTO dto);
    Materia requestToEntity(MateriaRequestDTO dto);

    //Entity -> DTO
    MateriaResponseDTO toResponseDto(Materia materia);

    //Entity -> DTO
    MateriaRequestDTO toRequestDto(Materia materia);
}
