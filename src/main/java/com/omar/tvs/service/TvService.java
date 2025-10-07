package com.omar.tvs.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.omar.tvs.dto.TvDTO;
import com.omar.tvs.entities.Marque;
import com.omar.tvs.entities.Tv;

public interface TvService {

    // CRUD Operations
    TvDTO saveTv(TvDTO tv);
    Tv updateTv(TvDTO tv);
    void deleteTv(Tv tv);
    void deleteTvById(Long id);
    TvDTO getTv(Long id);
    List<TvDTO> getAllTvs();

    // Pagination
    Page<Tv> getAllTvsParPage(int page, int size);

    // Search methods
    List<Tv> findByNomTv(String nom);
    List<Tv> findByNomTvContains(String nom);
    List<Tv> findByNomPrix(String nom, Double prix);

    // Marque methods
    List<Tv> findByMarque(Marque marque);
    List<Tv> findByMarqueIdMar(Long id);
    List<Marque> getAllMarques();

    // Sorting methods
    List<Tv> findByOrderByNomTvAsc();
    List<Tv> trierTvsNomsPrix();

    // DTO Conversion
    TvDTO convertEntityToDto(Tv tv);
    Tv convertDtoToEntity(TvDTO tvDto);
}
