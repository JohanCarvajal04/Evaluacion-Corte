package org.uteq.evaluacion.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Usuario {
    @Id
    @Column(nullable = false,name = "id_usuario")
    Long id;

    @Column(nullable = false, name = "username", length = 50)
    String username;

    @Column(nullable = false,name = "password", length = 255)
    String password;

    @Column(nullable = false, name = "rol", length = 20)
    String rol;
}
