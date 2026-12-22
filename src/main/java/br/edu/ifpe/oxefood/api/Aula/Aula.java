package br.edu.ifpe.oxefood.api.Aula;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class Aula {
    @Entity 

@Table(name = "Aula") 

@Getter 

@Setter 

@AllArgsConstructor 

@NoArgsConstructor 

public class Aula { 


    @Id 

    @GeneratedValue(strategy = GenerationType.SEQUENCE) 

    private Long id; 


    @Column 

    private String titulo; 

    @Column 

    private Integer ordemAula; 

    @Column 

    private Integer modulo; 

    @Column 

    private Integer cargaHorariaMinutos; 

    @Column 

    private LocalDate dataPublicacao; 

//um Episodio tenha relação com uma Serie;


