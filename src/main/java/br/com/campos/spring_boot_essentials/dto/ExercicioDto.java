package br.com.campos.spring_boot_essentials.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

public class ExercicioDto {

    @NotBlank // NULA, NEM VAZIA
    private String nome;
    @NotBlank
    private String grupoMuscular;
}
