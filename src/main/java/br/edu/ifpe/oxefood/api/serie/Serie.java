package br.edu.ifpe.oxefood.api.serie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class Serie {
    @Entity 

@Table(name = "Serie") 

@Getter 

@Setter 

@AllArgsConstructor 

@NoArgsConstructor 

public class Serie { 

 

    @Id 

    @GeneratedValue(strategy = GenerationType.SEQUENCE) 

    private Long id; 

 

    @Column 

    private String titulo; 

 

    @Column 

    private String sinopse; 

 

    @Column 

    private Integer anoLancamento; 
}
