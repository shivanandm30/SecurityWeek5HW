package com.Week5.SecurityWeek5HW.SecurityWeek5HW.service;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.dto.PostDto;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.PostEntity;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.User;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.exception.ResourceNotFoundException;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final ModelMapper modelMapper;
    private PostRepository postRepository;

    @Override
    public List<PostDto> getAllPost() {
        return postRepository.findAll().stream()
                .map(postEntity -> modelMapper.map(postEntity,PostDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PostDto createNewPost(PostDto inputPost) {
        PostEntity postEntity = modelMapper.map(inputPost,PostEntity.class);
        return modelMapper.map(postRepository.save(postEntity),PostDto.class);
    }

    @Override
    public PostDto getPostById(Long postId) {

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        log.info("user {}",user);

        PostEntity postEntity=postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Post with id: "+postId+" not found"));
        return modelMapper.map(postEntity, PostDto.class);
    }

    @Override
    public PostDto updatePost(PostDto inpPost, Long postId) {
        PostEntity olderPost = postRepository.findById(postId).orElseThrow(
                ()-> new ResourceNotFoundException("Post not found with Id" + postId)
        );
        inpPost.setId(postId);
        modelMapper.map(inpPost,olderPost);

        return modelMapper.map(postRepository.save(olderPost),PostDto.class);
    }
}
