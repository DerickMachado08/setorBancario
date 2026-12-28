package com.derick.setorbancario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "endereco")
@Entity
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "logradouro", nullable = false)
    @NotBlank
    private String logradouro;

    @Column(name = "numero", nullable = false)
    @NotBlank
    private String numero;

    @Column(name = "complemento", nullable = false)
    @NotBlank
    private String complemento;

    @Column(name = "bairro", nullable = false)
    @NotBlank
    private String bairro;

    @Column(name = "cidade", nullable = false)
    @NotBlank
    private String cidade;

    @Column(name = "uf", nullable = false)
    @NotBlank
    private String uf;

    @Column(name = "cep", nullable = false)
    @NotBlank
    private String cep;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

}
