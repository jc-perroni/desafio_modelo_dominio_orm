package com.cursodev.desafio.entities;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded=true)
@Entity
public class Bloco {

  @Id 
  @GeneratedValue(strategy= GenerationType.IDENTITY) 
  @EqualsAndHashCode.Include
  private Integer id;
  
  @Column(columnDefinition= "TIMESTAMP WITHOUT TIME ZONE")
  private Instant inicio;

  @Column(columnDefinition= "TIMESTAMP WITHOUT TIME ZONE")
  private Instant fim;

  @ManyToOne
  @JoinColumn(name="atividade_id")
  private Atividade atividade;

}
