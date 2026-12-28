package br.com.campos.spring_boot_essentials.database.repository;

import br.com.campos.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAvaliacoesFisicasEntity extends JpaRepository<AvaliacoesFisicasEntity ,Integer> {
}
