package br.com.campos.spring_boot_essentials.database.repository;

import br.com.campos.spring_boot_essentials.database.model.AlunosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface IAlunosRepository extends JpaRepository<AlunosEntity, Integer> {

    Optional<AlunosEntity> findByEmail(String email);

    @Query("SELECT a FROM AlunosEntity a LEFT JOIN FETCH a.avaliacoesFisicas WHERE a.id = :alunoId")
    Optional<AlunosEntity> findByIdFetch(@Param("alunoId") Integer alunoId);
}
