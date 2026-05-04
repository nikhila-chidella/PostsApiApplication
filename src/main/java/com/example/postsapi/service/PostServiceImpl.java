package com.example.postsapi.service;

import com.example.postsapi.model.Post;
import com.example.postsapi.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PostServiceImpl implements PostService{

    @Autowired
    private PostRepository postRepository;

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
    }

    @Override
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    @Override
    public Post updatePost(Long id, Post updatedPost) {
        Post post = postRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        post.setTitle(updatedPost.getTitle());
        post.setBody(updatedPost.getBody());
        post.setUserId(updatedPost.getUserId());
        return postRepository.save(post);
    }

    @Override
    public void deletePost(Long id) {
         postRepository.deleteById(id);
    }

    @Override
    public Page<Post> getPosts(String title, Long userId, int page, int size) {
        Page<Post> posts;
        Pageable pageable = PageRequest.of(page, size);
        if(title != null && userId != null){
            posts = postRepository.findByTitleContainingIgnoreCaseAndUserId(title, userId, pageable);
        }
        else if(title != null){
            posts = postRepository.findByTitleContainingIgnoreCase(title, pageable);
        }
        else if(userId != null){
            posts = postRepository.findByUserId(userId, pageable);
        }
        else{
            posts = postRepository.findAll(pageable);
        }
        return posts;
    }

}
