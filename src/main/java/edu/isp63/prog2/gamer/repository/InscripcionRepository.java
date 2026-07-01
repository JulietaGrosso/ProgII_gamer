package edu.isp63.prog2.gamer.repository;

import edu.isp63.prog2.gamer.entity.Inscripcion;
import edu.isp63.prog2.gamer.entity.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Integer> {



  List<Inscripcion> findByJugador_Id(Integer jugadorId);

  List<Inscripcion> findByTorneo_Id(Integer torneoId);

  boolean existsByJugadorIdAndTorneoId(Integer jugadorId, Integer torneoId);

  long countByTorneoId(Integer torneoId);

}
