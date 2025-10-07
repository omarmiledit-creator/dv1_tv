package com.omar.tvs.dto;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.omar.tvs.entities.Marque;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TvDTO {
    private Long idTv;
    private String nomTv;
    private Double prixTv;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent
    private Date dateCreation;

    private Marque marque;
}
