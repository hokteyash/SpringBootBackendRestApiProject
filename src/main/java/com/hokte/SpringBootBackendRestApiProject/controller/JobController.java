package com.hokte.SpringBootBackendRestApiProject.controller;


import com.hokte.SpringBootBackendRestApiProject.model.JobPost;
import com.hokte.SpringBootBackendRestApiProject.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {

    @Autowired
    private JobService jobService;

    // controller to get all jobs
    @GetMapping("jobs")
    public List<JobPost> getAllJobs()
    {
        return jobService.getAllJobs();
    }

    // controller to get single job
    @GetMapping("job/{id}")
    public JobPost getJob(@PathVariable("id") int id)
    {
        return jobService.getJob(id);
    }

    // Controller to add single job
    @PostMapping("job")
    public void addJob(@RequestBody JobPost job)
    {
        jobService.addJob(job);
    }

    @PutMapping("job")
    public JobPost updateJob(@RequestBody JobPost job)
    {
        return jobService.updateJob(job);
    }

    @DeleteMapping("job/{id}")
    public JobPost deleteJob(@PathVariable("id") int id)
    {
        return jobService.deleteJob(id);
    }

    @GetMapping("jobs/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
        return jobService.searchByKeyword(keyword);
    }

    @GetMapping("load")
    public void load(){
        jobService.load();
    }
}
