package edu.isp63.prog2.gamer.service.impl;

import edu.isp63.prog2.gamer.dto.JugadorCreateDto;
import edu.isp63.prog2.gamer.dto.JugadorResponseDto;
import edu.isp63.prog2.gamer.entity.Jugador;
import edu.isp63.prog2.gamer.repository.JugadorRepository;
import edu.isp63.prog2.gamer.service.JugadorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class JugadorServiceImpl implements JugadorService {

  // SI O SI LOS SERVICES NECESITAN INYECTAR REPOSITORY
  // Inyección de dependendencias por constructor
  // creo la variable que sea final
  private final JugadorRepository jugadorRepository;

  public JugadorServiceImpl(JugadorRepository jugadorRepository) {
    this.jugadorRepository = jugadorRepository;
  }

  @Override
  public List <JugadorResponseDto> listarTodosJugadores() {
    List<JugadorResponseDto> lista=
    jugadorRepository
        .findAll()
        .stream()
        .map(this::toResponseDto)
        .toList();


     return lista;
}



  private JugadorResponseDto toResponseDto(Jugador jugador){
     return new JugadorResponseDto(
            jugador.getId(),
            jugador.getNickname(),
            jugador.getEmail(),
            jugador.getRango());


  }

  @Override
  public JugadorResponseDto crearJugador(JugadorCreateDto jugador) {
    log.warn("JugadorCreateDto que intento guardar" + jugador.toString());

    Jugador jugadorEntity = new Jugador();

    jugadorEntity.setEmail(jugador.email());
    jugadorEntity.setNickname(jugador.nickname());
    jugadorEntity.setPassword(jugador.password());


    log.warn("Jugador que intento guardar" + jugadorEntity);

    if(jugadorRepository.existsByEmail(jugadorEntity.getEmail())){
      System.out.println("El email ya está registrado");
      return null;
    }

    Jugador jugadorGuardado= jugadorRepository.save(jugadorEntity);
    return new JugadorResponseDto(jugadorGuardado.getId(),
        jugadorGuardado.getNickname(),
        jugadorGuardado.getEmail(),
        jugadorGuardado.getRango());


    return null;
  }


}
