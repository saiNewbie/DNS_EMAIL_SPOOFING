package com.example.spoofdetector.repository;

import com.example.spoofdetector.entity.PatternRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatternRuleRepository extends JpaRepository<PatternRule, Long> {}
