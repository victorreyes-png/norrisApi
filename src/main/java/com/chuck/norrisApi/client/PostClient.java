package com.chuck.norrisApi.client;

import com.chuck.norrisApi.model.Post;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "post", url = "https://jsonplaceholder.typicode.com/")
public interface PostClient {
    @PostMapping("/posts")
    Post savePost(@RequestBody Post postDto);

    @GetMapping("/posts")
    List<Post> allPost();

    @GetMapping("users/{userId}/posts")
    List<Post> getPostsByUserId(@PathVariable Integer userId);

    @PostMapping("/posts/{id}")
    Post updatePost(@PathVariable Integer id, Post postDto);

    @PostMapping("/posts/{id}")
    void deletePost(@PathVariable Integer id);


}
