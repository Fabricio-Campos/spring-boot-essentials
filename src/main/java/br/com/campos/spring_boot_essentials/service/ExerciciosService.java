package br.com.campos.spring_boot_essentials.service;

import br.com.campos.spring_boot_essentials.database.model.ExerciciosEntity;
import br.com.campos.spring_boot_essentials.database.repository.IExerciciosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciciosService {

    private final IExerciciosRepository exerciciosRepository;

    public List<ExerciciosEntity> findAll(){
        return exerciciosRepository.findAll();
    }
}
