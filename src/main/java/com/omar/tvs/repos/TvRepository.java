package com.omar.tvs.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.omar.tvs.entities.Marque;
import com.omar.tvs.entities.Tv;

public interface TvRepository extends JpaRepository<Tv, Long> {

    // Trouver les TVs par nom exact
    List<Tv> findByNomTv(String nom);

    // Trouver les TVs dont le nom contient une chaîne
    List<Tv> findByNomTvContains(String nom);

    // Trouver par nom et prix
    @Query("SELECT t FROM Tv t WHERE t.nomTv LIKE %?1 AND t.prixTv > ?2")
    List<Tv> findByNomPrix(String nom, Double prix);

    // Trouver les TVs associés à une marque donnée
    @Query("SELECT t FROM Tv t WHERE t.marque = ?1")
    List<Tv> findByMarque(Marque marque);

    // Trier les TVs par nom (ordre croissant)
    List<Tv> findByOrderByNomTvAsc();

    @Query("SELECT t FROM Tv t ORDER BY t.nomTv ASC, t.prixTv DESC")
    List<Tv> trierTvsNomsPrix();

    @Query("SELECT t FROM Tv t WHERE t.marque.idMar = :id")
    List<Tv> findByMarqueIdMar(@Param("id") Long id);
}
