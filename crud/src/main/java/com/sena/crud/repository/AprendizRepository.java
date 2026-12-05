package com.sena.crud.repository;

import com.sena.crud.model.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {

    Optional<Aprendiz> findByDocumento(String documento);

    Optional<Aprendiz> findByCorreoIgnoreCase(String correo);

    @Query("""
            SELECT a FROM Aprendiz a
            WHERE LOWER(a.nombres) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(a.apellidos) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(CONCAT(a.nombres, ' ', a.apellidos)) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(a.documento) LIKE LOWER(CONCAT('%', :texto, '%'))
            ORDER BY a.id ASC
            """)
    List<Aprendiz> buscarPorNombreApellidoODocumento(@Param("texto") String texto);
}
