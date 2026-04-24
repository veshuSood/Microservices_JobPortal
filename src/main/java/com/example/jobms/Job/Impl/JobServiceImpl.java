package com.example.jobms.Job.Impl;


import com.example.jobms.Job.Job;
import com.example.jobms.Job.JobRepository;
import com.example.jobms.Job.JobService;
import com.example.jobms.Job.clients.CompanyClient;
import com.example.jobms.Job.clients.ReviewClient;
import com.example.jobms.Job.dto.JobDTO;
import com.example.jobms.Job.external.Company;
import com.example.jobms.Job.external.Review;
import com.example.jobms.Job.mapper.JobMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

   // private List<Job> jobs = new ArrayList<>();
    JobRepository jobRepository;

    @Autowired
    RestTemplate restTemplate;

    private CompanyClient companyClient;
    private ReviewClient reviewClient;

    public JobServiceImpl(JobRepository jobRepository, CompanyClient companyClient, ReviewClient reviewClient) {
        this.jobRepository = jobRepository;
        this.companyClient = companyClient;
        this.reviewClient = reviewClient;
    }


    @Override
    public List<JobDTO> findAll() {

        List<Job> jobs = jobRepository.findAll();

        List<JobDTO> result = new ArrayList<>();

        for (Job job : jobs) {
            result.add(convertToDTO(job));
        }

        return result;
    }
    private JobDTO convertToDTO(Job job) {

        Company company = null;
        List<Review> reviews = null;

        // Company call
        try {
            company = companyClient.getCompany(job.getCompanyId());
        } catch (Exception e) {
            System.out.println("Company service failed for id: " + job.getCompanyId());
           // company = getDefaultCompany();
        }

        // Review call
        try {
            reviews = reviewClient.getReviews(job.getCompanyId());
        } catch (Exception e) {
            System.out.println("Review service failed for job id: " + job.getId());
            reviews = new ArrayList<>();
        }

        return JobMapper.mapToJobWithCompanyDTO(job, company, reviews);
    }
    @Override
    public void createJob(Job job) {

        jobRepository.save(job);
    }

    @Override
    public JobDTO getJobByid(Long id) {

        Job job=jobRepository.findById(id).orElse(null);
        return convertToDTO(job);

    }

    @Override
    public Boolean deleteJobById(Long id) {

        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return true;
        }

        return false;
    }

    @Override
    public Boolean updateJob(Long id, Job updatedJob) {
        Optional<Job> jobOptional=jobRepository.findById(id);
        if(jobOptional.isPresent()){
            Job j=jobOptional.get();
            j.setTitle(updatedJob.getTitle());
            j.setDescription(updatedJob.getDescription());
            j.setLocation(updatedJob.getLocation());
            j.setMinSalary(updatedJob.getMinSalary());
            j.setMaxSalary(updatedJob.getMaxSalary());
            jobRepository.save(j);
            return true;
        }
        return false;
    }
}
