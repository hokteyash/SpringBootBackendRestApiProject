package com.hokte.SpringBootBackendRestApiProject.repo;

import com.hokte.SpringBootBackendRestApiProject.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class JobRepo {

    // In the future all the below jobs we will fetch from database
    private List<JobPost> jobs = new ArrayList<>(Arrays.asList(new JobPost(1,"Java Dev","Used on enterprise level, java dev",2,Arrays.asList("Java","Javascript")),new JobPost(2,"Azure Dev","Cloud Technology",1,Arrays.asList("Azure","DevOps","Docker","Jenkins"))));

    public List<JobPost> getAllJobs() {
        return jobs;
    }

    public void addJob(JobPost job) {
        jobs.add(job);
    }

    public JobPost getJob(int id) {
        for(JobPost job:jobs){
            if(job.getPostId()==id) {
                return job;
            }
        }
        return null;
    }

    public JobPost updateJob(JobPost job) {
        for(JobPost job1:jobs){
            if(job1.getPostId()==job.getPostId()) {
                job1.setPostId(job.getPostId());
                job1.setPostDesc(job.getPostDesc());
                job1.setPostProfile(job.getPostProfile());
                job1.setReqExperience(job.getReqExperience());
                job1.setPostTechStack(job.getPostTechStack());
                break;
            }
        }
        return job;
    }

    public JobPost deleteJob(int id) {
        for(JobPost job:jobs){
            if(job.getPostId()==id) {
                jobs.remove(job);
                return job;
            }
        }
        return null;
    }
}
