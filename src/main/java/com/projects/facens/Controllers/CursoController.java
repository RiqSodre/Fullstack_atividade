package com.projects.facens.Controllers;

import com.projects.facens.Models.Curso;
import com.projects.facens.Repositories.CursoRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoRepository repository;

    @GetMapping
    public List<Curso> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public Curso buscar(@PathVariable Long id){
        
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
    public Curso criar(@RequestBody Curso curso) {
        return repository.save(curso);
    }

    @PutMapping("/{id}")
    public Curso atualizar(@PathVariable Long id, @RequestBody Curso curso) {
        
        Curso c = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso não encontrado"));

        c.setDescricao(curso.getDescricao());
        c.setCargaHoraria(curso.getCargaHoraria());
        return repository.save(c);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
