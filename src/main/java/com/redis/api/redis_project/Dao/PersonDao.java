package com.redis.api.redis_project.Dao;

import com.redis.api.redis_project.Entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.UUID;

@Repository
public class PersonDao {


    @Autowired
    private RedisTemplate <String,Object> redisTemplate;

    private static final String KEY="PERSON";


    public Person save(Person person){

        person.setId(UUID.randomUUID().toString());
        redisTemplate.opsForHash().put(KEY,person.getId(),person);
        return person;
    }

    public Person getPerson(String id){
        return (Person) redisTemplate.opsForHash().get(KEY,id);
    }

    public Map<Object,Object> getAllPersons(){
        return redisTemplate.opsForHash().entries(KEY);
    }

    public void delete(String id){
        redisTemplate.opsForHash().delete(KEY,id);
    }

    public Person updatePerson(Person person){
       if(redisTemplate.opsForHash().hasKey(KEY,person.getId())){
            redisTemplate.opsForHash().put(KEY,person.getId(),person);
            return person;
       }else {
           throw new RuntimeException("User not found ");
       }
    }
}
