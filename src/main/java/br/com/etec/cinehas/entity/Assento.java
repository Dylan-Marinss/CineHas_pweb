package br.com.etec.cinehas.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;

@Getter
@Setter
@Entity
@Table(name = "TBL_ASSENTO")
public class Assento {
    @Id //Diz que esse campo é a chave-primaria na tabela
    @Column(name = "ID_ASSENTO")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAcento;
    @Column(name = "TX_FILEIRA")
    private String fileira;
    @Column(name = "NR_POSICAO")
    private Integer posicao;
    @Column(name = "ID_SALA")
    private Integer idSala;

    @ManyToOne
    @JoinColumn(name = "ID_SALA")
    private Sala sala;


}
