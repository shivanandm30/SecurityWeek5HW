package com.Week5.SecurityWeek5HW.SecurityWeek5HW.service;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.dto.PostDto;
import java.util.List;

public interface PostService {

    List<PostDto> getAllPost();

    PostDto createNewPost(PostDto inputPost);

    PostDto getPostById(Long postId);

    PostDto updatePost(PostDto inpPost, Long postId);
}
