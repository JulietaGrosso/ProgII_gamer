package edu.isp63.prog2.gamer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// los record son inmutables y el compilador genera automaticamente
// getters, constructores, equals y hashcode
// los atributos se ponen como argumentos
public record JugadorCreateDto(
  @NotBlank( message = "El nickname no puede estar vacío")
    String nickname,

  @Email( message = "Debe ingresar un email valido")
  String email,

  @NotBlank( message = "La contraseña no puede estar vacía")
  @Size(min = 3, max = 10, message = "La contraseña debe tener entre" +  " 3 y 10 caracteres. ")
    String password


) {



}
