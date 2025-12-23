package com.redis.api.redis_project.Entity;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Person  implements Serializable {


    private String id;
    private String name;
    private String email;
    private String password;
}
