package com.mahmudalam.jobportal.spring_boot_job_portal_app.controller;


import com.mahmudalam.jobportal.spring_boot_job_portal_app.interfaces.JobPostRepository;
import com.mahmudalam.jobportal.spring_boot_job_portal_app.interfaces.SearchRepository;
import com.mahmudalam.jobportal.spring_boot_job_portal_app.model.JobPostModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class JobPostController {

    @Autowired
    JobPostRepository repo;

    @Autowired
    SearchRepository search_repo;

    @ApiIgnore
    @RequestMapping(value = "/")
    public void redirect(HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui.html");
    }

    @GetMapping("/job-posts")
    public List<JobPostModel> getAllJobPosts(){
        return repo.findAll();
    }

    @GetMapping("/job-posts/{text}")
    public List<JobPostModel> search(@PathVariable String text){
        // A blank search term either matches everything or errors in the
        // search repository - reject it with a clear 400 instead.
        if (text == null || text.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Search text must not be blank");
        }
        return search_repo.findByText(text);
    }

    @PostMapping("/create-job-post")
    @ResponseStatus(HttpStatus.CREATED)
    public JobPostModel createJobPost(@Valid @RequestBody JobPostModel job_post){
        return repo.save(job_post);
    }
}
