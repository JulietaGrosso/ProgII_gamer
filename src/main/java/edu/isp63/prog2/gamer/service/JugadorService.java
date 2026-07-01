package edu.isp63.prog2.gamer.service;

import edu.isp63.prog2.gamer.dto.JugadorResponseDto;

import java.util.List;

public interface JugadorService {


    List<JugadorResponseDto> listarTodosJugadores();
    JugadorResponseDto crearJugador(JugadorResponseDto jugador);

}
