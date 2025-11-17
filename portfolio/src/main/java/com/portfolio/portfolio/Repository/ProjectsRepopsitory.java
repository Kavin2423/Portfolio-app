package com.portfolio.portfolio.Repository;

import com.portfolio.portfolio.Entity.Projects;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectsRepopsitory extends JpaRepository<Projects, Long> {
}
