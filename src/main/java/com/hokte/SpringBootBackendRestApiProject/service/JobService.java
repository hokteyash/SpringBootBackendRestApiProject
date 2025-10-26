package com.hokte.SpringBootBackendRestApiProject.service;
import com.hokte.SpringBootBackendRestApiProject.model.JobPost;
import com.hokte.SpringBootBackendRestApiProject.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo jobRepo;

    public List<JobPost> getAllJobs(){
        return jobRepo.getAllJobs();
    }

    public void addJob(JobPost job){
        jobRepo.addJob(job);
    }

    public JobPost getJob(int id) {
        return jobRepo.getJob(id);
    }

    public JobPost updateJob(JobPost job) {
        return jobRepo.updateJob(job);
    }

    public JobPost deleteJob(int id) {
        return jobRepo.deleteJob(id);
    }

    public void load() {
        jobRepo.load();
    }

    public List<JobPost> searchByKeyword(String keyword) {
        return jobRepo.searchByKeyword(keyword);
    }
}
