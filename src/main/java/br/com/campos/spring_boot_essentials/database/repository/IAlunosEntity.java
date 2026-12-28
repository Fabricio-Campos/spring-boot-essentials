package br.com.campos.spring_boot_essentials.database.repository;

import br.com.campos.spring_boot_essentials.database.model.AlunosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAlunosEntity extends JpaRepository<AlunosEntity, Integer> {
}
