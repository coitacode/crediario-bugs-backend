package com.crediario.bugs.crediario.finaciero.bugs.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bugs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bug {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fechaReporte;
    private String titulo;
    private String descripcion;
    private String moduloPantalla;
    private String prioridad;
    private  String estado;
    private String reportadoPor;
    private String asignadoA;
    private String comentarios;
    private String version;
    private String notas;
    private String ticket;
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;


}