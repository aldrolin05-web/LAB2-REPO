package com.example.lab2ejercicios.repository;
import com.example.lab2ejercicios.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, String> {
    List<Job> findAllByOrderByJobTitleAsc();
}
