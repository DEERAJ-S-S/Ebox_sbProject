package com.example.demo.Repo;

import com.example.demo.Entity.TableEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaRepo extends JpaRepository<TableEntity,Integer> {
}
