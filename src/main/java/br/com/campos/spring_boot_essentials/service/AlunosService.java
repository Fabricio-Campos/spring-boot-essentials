package br.com.campos.spring_boot_essentials.service;

import br.com.campos.spring_boot_essentials.database.model.AlunosEntity;
import br.com.campos.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import br.com.campos.spring_boot_essentials.database.model.TreinosEntity;
import br.com.campos.spring_boot_essentials.database.repository.IAlunosRepository;
import br.com.campos.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import br.com.campos.spring_boot_essentials.database.repository.ITreinosRepository;
import br.com.campos.spring_boot_essentials.dto.AlunoDto;
import br.com.campos.spring_boot_essentials.exception.BadRequestException;
import br.com.campos.spring_boot_essentials.exception.NotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunosService {

    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final ITreinosRepository treinosRepository;
    private final IAlunosRepository alunosRepository;
    private final JsonMapper.Builder builder;

    public void criarAluno(@Valid AlunoDto alunoDto){
        AlunosEntity aluno = alunosRepository.findByEmail(alunoDto.getEmail())
                .orElse(null);

        if(aluno != null){
            throw new BadRequestException("Aluno já cadastrado com esse email");
        }

        alunosRepository.save(AlunosEntity.builder()
                .nome(alunoDto.getNome())
                .email(alunoDto.getEmail())
                .build());
    }

    public AvaliacoesFisicasEntity getAlunoAvaliacao(Integer alunoId) throws NotFoundException {
        AlunosEntity aluno = alunosRepository.findByIdFetch(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacoesFisicas();
        if (avaliacao == null){
            throw new NotFoundException("Avaliação física não encontrada para este aluno");
        }
        return avaliacao;
    }

    @Transactional(rollbackFor = Exception.class)

    public void deletarAluno(Integer alunoId) throws NotFoundException{

        //trasacao begin


        AlunosEntity aluno = alunosRepository.findByIdFetch(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        //1. deletar treinos do aluno
        List<Integer> treinosAlunosIds = aluno.getTreinos().stream()
            .map(TreinosEntity::getId)
            .toList();

        treinosRepository.deleteAllById(treinosAlunosIds);
        //2. deletar o aluno
        alunosRepository.deleteById(alunoId);

        if(1 == 1){
            throw new RuntimeException("Aluno deletado com sucesso");
        }
        //3. deletar
        //Erro INESPERADO
        //transacao rollback

        var avaliacao = aluno.getAvaliacoesFisicas();
        if (avaliacao != null) {
            avaliacoesFisicasRepository.deleteById(avaliacao.getId());
        }

        //transacao commit
    }
}
