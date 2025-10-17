package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.TipoPagamentoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_FORMA_PAGAMENTO")
public class FormaPagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FORMA_PAGAMENTO")
    private Long id;
    @Column(name = "TX_NOME")
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_TIPO")
    private TipoPagamentoEnum tipo;

}
