package edu.isp63.prog2.gamer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HolaController {

  //Son puntos de acceso a endponits
  //la operación de la ruta es GET, y la url es /mensajes
  @GetMapping("/mensajes")
  public String saludar() {
    return "Hola mundo spring boot en ganarApplication";
  }


  @GetMapping("/mensajes/{nombre}")
  public String saludar(@PathVariable String nombre) {
    return "Hola mundo spring boot en ganarApplication, " + nombre;
  }





}







