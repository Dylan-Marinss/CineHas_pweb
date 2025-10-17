package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.StatusPedidoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "TBL_PEDIDO ")
public class Pedido {
    @Id
    @Column(name = "ID_PEDIDO ")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;
    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;
    @Column(name = "TP_STATUS")
    @Enumerated(EnumType.STRING)
    private StatusPedidoEnum status;

    @ManyToOne
    @JoinTable(name = "TBL_REL_PEDIDO_INGRESSO",
            joinColumns = @JoinColumn(name = "ID_PEDIDO"), inverseJoinColumns =
            @JoinColumn (name = "ID_INGRESSO"))

    private List<Ingresso> ingressos;

}
