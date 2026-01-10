package com.example.spoofdetector.repository;

import com.example.spoofdetector.entity.DetectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetectionRepository extends JpaRepository<DetectionEntity, Long> {
    DetectionEntity findTopByDomainOrderByCheckedAtDesc(String domain);
}