
package com.projects.facens.Repositories;

import com.projects.facens.Models.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaRepository 
extends JpaRepository<Matricula, Long> {
    
}
