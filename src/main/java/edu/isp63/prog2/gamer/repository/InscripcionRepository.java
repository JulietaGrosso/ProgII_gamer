package edu.isp63.prog2.gamer.repository;

import edu.isp63.prog2.gamer.entity.Inscripcion;
import edu.isp63.prog2.gamer.entity.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Integer> {

  List<Inscripcion> findByJugador_Id(Integer jugadorId);

  List<Inscripcion> findByTorneo_Id(Integer torneoId);

  boolean existsByJugadorIdAndTorneoId(String jugadorId, String torneoId);

  long countByTorneoId(Integer torneoId);

}
