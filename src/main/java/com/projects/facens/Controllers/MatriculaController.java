package com.projects.facens.Controllers;

import com.projects.facens.Models.Aluno;
import com.projects.facens.Models.Matricula;
import com.projects.facens.Repositories.MatriculaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaRepository repository;

    @GetMapping
    public List<Matricula> listar() {
        return repository.findAll();
    }

    List<String> periodosValidos = List.of("manha", "tarde", "noite");
    
    @GetMapping("/{id}")
    public Matricula buscar(@PathVariable Long id){
        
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
    public Matricula criar(@RequestBody Matricula matricula) {
        
        if (!periodosValidos.contains(matricula.getPeriodo().toLowerCase())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Período inválido. Use: manha, tarde ou noite"
            );
        }
        
        return repository.save(matricula);
    }

    @PutMapping("/{id}")
    public Matricula atualizar(@PathVariable Long id, @RequestBody Matricula matricula) {
        
        Matricula m = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));

        if (!periodosValidos.contains(matricula.getPeriodo().toLowerCase())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Período inválido. Use: manha, tarde ou noite"
            );
        }
        
        m.setIdAluno(matricula.getIdAluno());
        m.setIdCurso(matricula.getIdCurso());
        m.setPeriodo(matricula.getPeriodo().toLowerCase());
        
        return repository.save(m);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
