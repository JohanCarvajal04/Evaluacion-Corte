package org.uteq.evaluacion.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Materia {
    @Id
    @Column(nullable = false,name ="id_materia")
    Long id;

    @Column(nullable = false,name = "codigo", unique = true, length = 6)
    String codigo;

    @Column(name = "nombre",length = 80)
    String nombre;

    @Column(name = "creditos",nullable = false)
    Integer creditos;

    @Column(name = "semestre", nullable = false)
    Integer semestre;

    @Column(name = "estado" )
    Boolean estado;

}
