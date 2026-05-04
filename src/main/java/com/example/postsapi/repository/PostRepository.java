package com.example.postsapi.repository;

import com.example.postsapi.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    // title_like (LIKE query)
    Page<Post> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    //userId filter
    Page<Post> findByUserId(Long id, Pageable pageable);

    // combined filter
    Page<Post> findByTitleContainingIgnoreCaseAndUserId(String title, Long userId, Pageable pageable);

}
