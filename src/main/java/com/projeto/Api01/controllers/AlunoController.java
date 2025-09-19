package com.projeto.Api01.controllers;

import com.projeto.Api01.models.Aluno;
import com.projeto.Api01.repositories.AlunoRepository;
import com.projeto.Api01.services.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {
    @Autowired
    private AlunoService alunoService;

    @GetMapping
    public List<Aluno> getAll(){
        return alunoService.buscarTodos();
    }
    @PostMapping
    public Aluno add(@RequestBody Aluno aluno){
        return alunoService.criarAluno(aluno);
    }
    @GetMapping("/aprovados")
    public List<Aluno> getAprovados(){
        return alunoService.buscarAlunosAprovados();
    }
    @GetMapping("/cidade/{cidade}")
    public List<Aluno> getAlunosByCidade(@PathVariable String cidade){
        return alunoService.buscarAlunoPorCidade(cidade);
    }



}
