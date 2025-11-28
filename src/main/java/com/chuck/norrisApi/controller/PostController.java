package com.chuck.norrisApi.controller;

import com.chuck.norrisApi.model.Post;
import com.chuck.norrisApi.service.postService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private postService postService; //inyectamos el servicio

    //Endpoint para consumo de la Api
    @GetMapping("/consultaApi")
    public ResponseEntity<String> ConsultaDataAsync() {
        postService.fetchSaveAsync();
        return  new ResponseEntity<>("El consumo de la Api ha comenzado de forma asincrona", HttpStatus.CREATED);
    }

    //Endpoint para consultar los datos almacenados en mi DB
    @GetMapping("/local")
    public ResponseEntity<List<Post>> getLocalPosts() {
        return new ResponseEntity<>(postService.getPostsDb(), HttpStatus.OK);
    }

    @GetMapping("/local/{userId}")
    public ResponseEntity<List<Post>> getPostsUserId(@PathVariable Integer userId) {
        return new ResponseEntity<>(postService.getPostByUserDb(userId), HttpStatus.OK);
    }

    @PutMapping("/local/{id}")
    public ResponseEntity<Post> updateLocal(@PathVariable Integer id, @RequestBody Post post) {

        Post postDb = postService.updateDb(id, post);

        return new ResponseEntity<>(postDb, HttpStatus.OK);
    }

    @DeleteMapping("/local/{id}")
    public ResponseEntity<?> deleteLocal(@PathVariable Integer id) {
        postService.deleteDb(id);
        return new ResponseEntity<>("Post con ID" +id+ "eliminado localmente",HttpStatus.OK);
    }
}
