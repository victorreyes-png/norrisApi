package com.chuck.norrisApi.service;

import com.chuck.norrisApi.client.PostClient;
import com.chuck.norrisApi.model.Post;
import com.chuck.norrisApi.repository.PostRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class postService {

    @Autowired
    PostClient postClient;

    @Autowired
    PostRepository  postRepository;

    @Async
    public CompletableFuture<List<Post>> fetchSaveAsync() {

        List<Post> postsApi = postClient.allPost();

        List<Post> savedPosts = postRepository.saveAll(postsApi);

        return CompletableFuture.completedFuture(savedPosts);
    }

    public List<Post> getPostsDb() {
        return postRepository.findAll();
    }

    public List<Post> getPostByUserDb(Integer userId) {
        return postRepository.findByUserId(userId);
    }

    @Transactional
    public Post saveDb(Post post) {
        return postRepository.save(post);
    }

    @Transactional
    public Post updateDb(Integer id, Post post) {
        post.setId(id);
        return  postRepository.save(post);
    }

    @Transactional
    public void deleteDb(Integer id) {
        postRepository.deleteById(id);
    }
}
