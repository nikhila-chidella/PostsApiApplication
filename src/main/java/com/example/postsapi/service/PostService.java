package com.example.postsapi.service;

import com.example.postsapi.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PostService {

    Page<Post> getPosts(String titleLike, Long userId, int page, int size);

    Post getPostById(Long id);

    Post createPost(Post post);

    Post updatePost(Long id, Post post);

    void deletePost(Long id);

}
