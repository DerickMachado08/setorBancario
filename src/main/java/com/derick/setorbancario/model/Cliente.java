package com.derick.setorbancario.model;

import com.derick.setorbancario.enumerated.StatusCliente;
import com.derick.setorbancario.enumerated.TipoCliente;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "cliente")
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Cliente {
    @Column(name = "idCliente")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(name = "email", nullable = false, unique = true, length = 140)
    @Email
    private String email;

    @NotBlank
    @Column(name = "password", nullable = false, length = 140)
    private String password;

    @NotBlank
    @Column(name = "telefone" , nullable = false, length = 26)
    private String telefone;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "tipo_cliente" , nullable = false)
    private TipoCliente tipo_cliente;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "status" , nullable = false)
    private StatusCliente status;

    @Column(name = "data_cadastro" , nullable = false)
    private LocalDateTime data_cadastro = LocalDateTime.now();


}
