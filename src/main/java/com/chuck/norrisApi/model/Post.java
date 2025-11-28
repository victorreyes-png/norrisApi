package com.chuck.norrisApi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "post_api")
@Data
public class Post {
    @Id
    private Integer userId;
    private Integer id;
    private String title;
    private Boolean completed;

}
