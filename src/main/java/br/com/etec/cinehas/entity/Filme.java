package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.GeneroEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_FILME")
public class Filme {
        @Id //Diz que esse campo é a chave-primaria na tabela
        @Column(name = "ID_FILME")
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "TX_NOME")
        private String nome;
        @Column(name = "NR_DURACAO")
        private Integer duracao;
        @Column(name = "TP_GENERO")
        @Enumerated(EnumType.STRING) //Quando a gente tem um enum a gente tem que definir o tipo dele
        private GeneroEnum genero;
        @Column(name = "TP_CLASSIFICACAO")
        private String classificacao;
        @Column(name = "NR_ANO") //Nome na coluna no banco
        private Integer ano;
        @Column(name = "TX_CAPA")
        private String capa;
        @Column(name = "TX_DIRETOR")
        private String diretor;
        @Column(name = "TX_ELENCO")
        private String elenco;
        @Column(name = "TX_DESCRICAO")
        private String descricao;
        @Column(name = "NR_AVALIACAO")
        private Double avaliacao;
        @Column(name = "NR_PRECO")
        private Double preco;


        //Relacionamento One To One
        /*Class Telefone{
        * @id
        * print int id;
        * @OneToOne
        * @JoinColumn(nome="id.cliente"
        * private Cliente cliente;*/

        //Relacionamento MuitosParaUm(ManyToOne)
        /*Private int id;
        * @ManyToOne
        * @JoinColunm(nome="id.cliente"
        * private Cliente cliente;*/

        //ManyToMary veremos uma lista.
}
