package com.spring.doc.rest_api.repository;

import com.spring.doc.rest_api.domain.Materia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MateriaRepository extends PagingAndSortingRepository<Materia, Long>, JpaRepository<Materia,Long> {


    @Query(value = "select * from materia where (:search is null or nome like %:search%)"
    ,nativeQuery = true)
    Page<Materia> findAll(@Param("search") String search, Pageable pageable);


    @Override
    Materia save(Materia materia);


}
