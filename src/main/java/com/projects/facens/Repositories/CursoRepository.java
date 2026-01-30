
package com.projects.facens.Repositories;

import com.projects.facens.Models.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository 
extends JpaRepository<Curso, Long> {
    
}
