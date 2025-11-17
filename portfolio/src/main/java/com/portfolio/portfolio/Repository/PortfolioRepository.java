package com.portfolio.portfolio.Repository;

import com.portfolio.portfolio.Entity.PersonalDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository extends JpaRepository<PersonalDetails,Long> {
}
