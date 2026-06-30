package org.example.studentdetails.repo;

import org.example.studentdetails.entity.SEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SRepo extends JpaRepository<SEntity,Integer> {
}
