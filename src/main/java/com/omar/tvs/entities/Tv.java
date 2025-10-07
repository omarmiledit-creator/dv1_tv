package com.omar.tvs.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import groovyjarjarantlr4.v4.runtime.misc.NotNull;

@Entity
public class Tv {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTv;

    @NotNull
    @Size(min = 4, max = 50)
    private String nomTv;

    @Min(value = 10)
    @Max(value = 10000)
    private Double prixTv;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent
    private Date dateCreation;

    @ManyToOne
    private Marque marque;

    public Tv() {
        super();
    }

    public Tv(String nomTv, Double prixTv, Date dateCreation) {
        super();
        this.nomTv = nomTv;
        this.prixTv = prixTv;
        this.dateCreation = dateCreation;
    }

    // Getters and Setters
    public Long getIdTv() {
        return idTv;
    }

    public void setIdTv(Long idTv) {
        this.idTv = idTv;
    }

    public String getNomTv() {
        return nomTv;
    }

    public void setNomTv(String nomTv) {
        this.nomTv = nomTv;
    }

    public Double getPrixTv() {
        return prixTv;
    }

    public void setPrixTv(Double prixTv) {
        this.prixTv = prixTv;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    @Override
    public String toString() {
        return "Tv [idTv=" + idTv +
               ", nomTv=" + nomTv +
               ", prixTv=" + prixTv +
               ", dateCreation=" + dateCreation + "]";
    }
}
