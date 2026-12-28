package com.derick.setorbancario.model;

import com.derick.setorbancario.enumerated.Statustransacao;
import com.derick.setorbancario.enumerated.TipoTransacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "transacao")
@Entity
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "valor", nullable = false)
    private BigDecimal valor;

    @Column(name = "dataHora", nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoTransacao", nullable = false)
    private TipoTransacao tipoTransacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "statusTransacao", nullable = false)
    private Statustransacao statustransacao;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;


}
