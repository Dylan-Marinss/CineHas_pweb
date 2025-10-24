package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.ClassificacaoIndicativaEnum;
import br.com.etec.cinehas.enums.GeneroEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_FILME")
public class Filme {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ID_FILME")
        private Long id;
        @Column(name = "TX_NOME")
        private String nome;
        @Column(name = "NR_DURACAO")
        private Integer duracao;
        @Column(name = "TP_GENERO")
        @Enumerated(EnumType.STRING)
        private GeneroEnum genero;
        @Column(name = "TP_CLASSIFICACAO")
        @Enumerated(EnumType.STRING)
        private ClassificacaoIndicativaEnum classificaoIndicativa;
        @Column(name = "TX_CAPA")
        private String capa;
        @Column(name = "TX_DIRETOR")
        private String diretor;
        @Column(name = "TX_ELENCO")
        private String elenco;
        @Column(name = "TX_DESCRICAO")
        private String descricao;
        @Column(name = "NR_ANO")
        private Integer ano;
        @Column(name = "NR_AVALIACAO")
        private double avaliacao;
}