package com.projects.facens.Repositories;

import com.projects.facens.Models.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository 
extends JpaRepository<Aluno, Long> {
    
}
