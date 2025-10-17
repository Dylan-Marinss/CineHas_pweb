package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.GeneroEnum;
import br.com.etec.cinehas.enums.TipoIngressoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_INGRESSO")

public class Ingresso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_INGRESSO")
    private Long id;
    @Column(name = "NR_PRECO")
    private double preco;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_INGRESSO")
    private TipoIngressoEnum tipo;


    @OneToOne
    @JoinColumn(name = "ID_ASSENTO")
    private  Assento assento;

    @OneToOne
    @JoinColumn(name = "ID_SESSAO")
    private Sessao sessao;




}
