package edu.isp63.prog2.gamer.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import io.micrometer.common.lang.NonNull;

@Entity
@Table(name="Torneos")
@Data //getters setters toString equals hashcode
@NoArgsConstructor //constructor sin los arg
@AllArgsConstructor // constructor con todos los argumentos
public class Torneo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "nombre_torneo", nullable = false, length = 100)
  @NotBlank
  @NonNull
  private String nombreTorneo;

  @Column(name = "nombre_juego", nullable = false, length = 50)
  @NotBlank
  @NotNull
  private String nombreJuego;

  @Column(precision = 18, scale = 2)
  private BigDecimal precio;

  private int cupo;

  @Column(length = 30, nullable = false)
  private String plataforma;
}
