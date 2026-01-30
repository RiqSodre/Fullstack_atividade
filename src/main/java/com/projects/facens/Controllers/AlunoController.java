package com.projects.facens.Controllers;

import com.projects.facens.Models.Aluno;
import com.projects.facens.Repositories.AlunoRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private AlunoRepository repository;

    @GetMapping
    public List<Aluno> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable Long id){
        
        try
        {
            return repository.getOne(id);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno criar(@RequestBody Aluno aluno) {
        return repository.save(aluno);
    }

    @PutMapping("/{id}")
    public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno aluno) {

        Aluno a = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"));

        a.setNome(aluno.getNome());
        a.setCpf(aluno.getCpf());

        return repository.save(a);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
