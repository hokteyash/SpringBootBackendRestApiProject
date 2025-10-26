package com.hokte.SpringBootBackendRestApiProject;

import com.hokte.SpringBootBackendRestApiProject.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobJpaRepo extends JpaRepository<JobPost,Integer> {
    List<JobPost> findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(String postProfile, String postDesc);
}
