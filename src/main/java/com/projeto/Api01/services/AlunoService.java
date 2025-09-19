package com.projeto.Api01.services;

import com.projeto.Api01.models.Aluno;
import com.projeto.Api01.repositories.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {
    private AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> buscarTodos(){
        return alunoRepository.findAll();
    }

    public Aluno buscarPeloId(Long id){
        Optional<Aluno> aluno =  alunoRepository.findById(id);
        return aluno.orElse(null);
    }

    public Aluno criarAluno(Aluno aluno){
        return alunoRepository.save(aluno);
    }
    public List<Aluno> buscarAlunosAprovados(){
        return alunoRepository.findByMediaGreaterThan(7.0);
    }
    public List<Aluno> buscarAlunoPorCidade(String cidade){
        return alunoRepository.findByCidade(cidade);
    }


}
