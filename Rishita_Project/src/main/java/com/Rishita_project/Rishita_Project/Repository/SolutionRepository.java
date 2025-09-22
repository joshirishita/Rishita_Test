package com.Rishita_project.Rishita_Project.Repository;

import com.Rishita_project.Rishita_Project.Model.Solution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolutionRepository extends JpaRepository<Solution, Long> {
}
