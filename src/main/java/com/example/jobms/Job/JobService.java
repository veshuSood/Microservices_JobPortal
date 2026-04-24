package com.example.jobms.Job;

import com.example.jobms.Job.dto.JobDTO;

import java.util.List;

public interface JobService {
    List<JobDTO> findAll();
    void createJob(Job job);

    JobDTO getJobByid(Long id);

    Boolean deleteJobById(Long id);

    Boolean updateJob(Long id, Job updatedJob);
}
