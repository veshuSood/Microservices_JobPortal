package com.example.jobms.Job;

import com.example.jobms.Job.dto.JobDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {
    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("")
    public List<JobDTO> findAll() {


        return jobService.findAll();
    }

    @PostMapping("")
    public String createJob(@RequestBody Job job) {
        jobService.createJob(job);

        return "Job added successfully";
    }
    @GetMapping("/{id}")
    public ResponseEntity<JobDTO> getJobById(@PathVariable Long id){
        JobDTO jobDTO =jobService.getJobByid(id);
        if(jobDTO ==null) return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(jobDTO, HttpStatus.OK);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id){

        boolean deleted = jobService.deleteJobById(id);

        if (deleted) {
            return ResponseEntity.ok("Job deleted");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Job does not exist");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJobByid(@PathVariable Long id,@RequestBody Job updatedJob){
        Boolean updated=jobService.updateJob(id,updatedJob);
        if(updated){
            return new ResponseEntity<>("Job updated successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("job not updated error",HttpStatus.NOT_FOUND);
    }

}
