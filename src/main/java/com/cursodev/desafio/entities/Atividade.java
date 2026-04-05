package com.cursodev.desafio.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Setter;

@Entity @Data @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class Atividade {

  @Id @EqualsAndHashCode.Include @GeneratedValue(strategy= GenerationType.IDENTITY)
  private Integer id;
  private String nome;
  @Column(columnDefinition="TEXT")
  private String descricao;
  private Double preco;

  @ManyToMany
  @JoinTable(name="tb_atividades_participantes",
    joinColumns = @JoinColumn(name="atividade_id"),
    inverseJoinColumns= @JoinColumn(name="participante_id"))
  @Setter(AccessLevel.NONE)
  private final List<Participante> participantes;

  @OneToMany(mappedBy="atividade")
  @Setter(AccessLevel.NONE)
  private final List<Bloco> blocos;
  
  @ManyToOne
  @JoinColumn(name="categoria_id")
  private Categoria categoria;

}
