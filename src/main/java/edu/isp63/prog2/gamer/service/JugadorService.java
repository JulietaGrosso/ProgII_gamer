package edu.isp63.prog2.gamer.service;

import edu.isp63.prog2.gamer.dto.JugadorCreateDto;
import edu.isp63.prog2.gamer.dto.JugadorResponseDto;

import java.util.List;

public interface JugadorService {
    List<JugadorResponseDto> listarTodosJugadores();
    JugadorResponseDto crearJugador(JugadorCreateDto jugador);

}
