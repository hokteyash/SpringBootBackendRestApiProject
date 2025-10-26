package com.hokte.SpringBootBackendRestApiProject.repo;

import com.hokte.SpringBootBackendRestApiProject.JobJpaRepo;
import com.hokte.SpringBootBackendRestApiProject.model.JobPost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class JobRepo {

    @Autowired
    private JobJpaRepo jobJpaRepo;

    public List<JobPost> getAllJobs() {
        return jobJpaRepo.findAll();
    }

    public void addJob(JobPost job) {
        jobJpaRepo.save(job);
    }

    public JobPost getJob(int id) {
        return jobJpaRepo.findById(id).orElse(null);
    }

    public JobPost updateJob(JobPost job) {
        jobJpaRepo.save(job);
        return job;
    }

    public JobPost deleteJob(int id) {
         JobPost job = jobJpaRepo.findById(id).orElse(null);
         if(job==null) return null;
         jobJpaRepo.delete(job);
         return job;
    }

    public void load() {
        List<JobPost> jobs = new ArrayList<>(List.of(
                new JobPost(1, "Software Engineer", "Exciting opportunity for a skilled software engineer.", 3, List.of("Java", "Spring", "SQL")),
                new JobPost(2, "Data Scientist", "Join our data science team and work on cutting-edge projects.", 5, List.of("Python", "Machine Learning", "TensorFlow")),
                new JobPost(3, "Frontend Developer", "Create amazing user interfaces with our talented frontend team.", 2, List.of("JavaScript", "React", "CSS")),
                new JobPost(4, "Network Engineer", "Design and maintain our robust network infrastructure.", 4, List.of("Cisco", "Routing", "Firewalls")),
                new JobPost(5, "UX Designer", "Shape the user experience with your creative design skills.", 3, List.of("UI/UX Design", "Adobe XD", "Prototyping"))));
        jobJpaRepo.saveAll(jobs);
    }

    public List<JobPost> searchByKeyword(String keyword) {
        return jobJpaRepo.findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(keyword, keyword);
    }
}
