package com.student.Joblisting.controller;
import com.student.Joblisting.repository.PostRepository;
import com.student.Joblisting.modal.Post;
import com.student.Joblisting.repository.SearchRepositoryImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class PostController {

    @Autowired
    PostRepository repo;

    @Autowired
    SearchRepositoryImp srepo;

    @GetMapping("/count")
    public long count() {

        return repo.count();
    }

    @GetMapping("/allPosts")
    @CrossOrigin
    public List<Post> getAllPost(){

        return repo.findAll();
    }

    @GetMapping("/posts/{text}")
    @CrossOrigin
    public List<Post> search(@PathVariable String text){
        return srepo.findByText(text);
    }

    @PostMapping("/post")
    @CrossOrigin
    public Post addPost(@RequestBody Post post){
        return repo.save(post);
    }
}
