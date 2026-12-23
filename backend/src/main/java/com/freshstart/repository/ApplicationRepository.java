package com.freshstart.repository;

import com.freshstart.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<JobApplication, Long> {}
