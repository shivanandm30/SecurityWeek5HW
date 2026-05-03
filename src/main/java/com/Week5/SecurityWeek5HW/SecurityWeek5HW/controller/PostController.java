package com.Week5.SecurityWeek5HW.SecurityWeek5HW.controller;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.dto.PostDto;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDto> getAllPosts() {
        return postService.getAllPost();
    }

    @PostMapping
    public PostDto createNewPost(@RequestBody PostDto inputPost) {
        return postService.createNewPost(inputPost);
    }

    @GetMapping("/{postId}")
    public PostDto getPostById(@PathVariable Long postId) {
        return postService.getPostById(postId);
    }

    @PutMapping("/{postId}")
    public PostDto updatePost(@RequestBody PostDto inpPost, @PathVariable Long postId){
        return postService.updatePost(inpPost,postId);
    }
}
