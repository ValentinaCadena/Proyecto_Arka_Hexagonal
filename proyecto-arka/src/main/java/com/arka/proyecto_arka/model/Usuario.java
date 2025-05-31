package com.arka.proyecto_arka.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_usuario")
    private String nombreUsuario;

    private String contrasenaHash;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    @OneToOne(mappedBy = "usuario")
    @JsonManagedReference
    private Cliente cliente;
}

enum Rol {
    ADMIN, OPERADOR, CLIENTE
}