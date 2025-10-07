package com.omar.tvs.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.omar.tvs.dto.TvDTO;
import com.omar.tvs.entities.Marque;
import com.omar.tvs.entities.Tv;
import com.omar.tvs.repos.MarqueRepository;
import com.omar.tvs.repos.TvRepository;

@Service
public class TvServiceImpl implements TvService {

    @Autowired
    private TvRepository tvRepository;

    @Autowired
    private MarqueRepository marqueRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public TvDTO saveTv(TvDTO tv) {
        return convertEntityToDto(tvRepository.save(convertDtoToEntity(tv)));
    }

    @Override
    public Tv updateTv(TvDTO tv) {
        return tvRepository.save(convertDtoToEntity(tv));
    }

    @Override
    public void deleteTv(Tv tv) {
        tvRepository.delete(tv);
    }

    @Override
    public void deleteTvById(Long id) {
        tvRepository.deleteById(id);
    }

    @Override
    public TvDTO getTv(Long id) {
        return convertEntityToDto(tvRepository.findById(id).orElse(null));
    }

    @Override
    public List<TvDTO> getAllTvs() {
        return tvRepository.findAll().stream()
            .map(this::convertEntityToDto)
            .collect(Collectors.toList());
    }

    @Override
    public Page<Tv> getAllTvsParPage(int page, int size) {
        return tvRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Tv> findByNomTv(String nom) {
        return tvRepository.findByNomTv(nom);
    }

    @Override
    public List<Tv> findByNomTvContains(String nom) {
        return tvRepository.findByNomTvContains(nom);
    }

    @Override
    public List<Tv> findByNomPrix(String nom, Double prix) {
        return tvRepository.findByNomPrix(nom, prix);
    }

    @Override
    public List<Tv> findByMarque(Marque marque) {
        return tvRepository.findByMarque(marque);
    }

    @Override
    public List<Tv> findByMarqueIdMar(Long id) {
        return tvRepository.findByMarqueIdMar(id);
    }

    @Override
    public List<Tv> findByOrderByNomTvAsc() {
        return tvRepository.findByOrderByNomTvAsc();
    }

    @Override
    public List<Tv> trierTvsNomsPrix() {
        return tvRepository.trierTvsNomsPrix();
    }

    @Override
    public List<Marque> getAllMarques() {
        return marqueRepository.findAll();
    }

    @Override
    public Tv convertDtoToEntity(TvDTO tvDto) {
        return modelMapper.map(tvDto, Tv.class);
    }

    @Override
    public TvDTO convertEntityToDto(Tv tv) {
        return modelMapper.map(tv, TvDTO.class);
    }
}
