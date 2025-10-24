package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.StatusPagamentoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_PAGAMENTO")
public class Pagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PAGAMENTO")
    private Long id;
    @Column(name="NR_VALOR")
    private double valor;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_STATUS")
    private StatusPagamentoEnum status;

    @OneToOne
    @JoinColumn(name = "ID_PEDIDO")
    private Pedido pedido;
    @ManyToOne
    @JoinColumn(name = "ID_FORMA_PAGAMENTO")
    private FormaPagamento formaPagamento;

}
