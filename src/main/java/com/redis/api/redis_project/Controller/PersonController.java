package com.redis.api.redis_project.Controller;

import com.redis.api.redis_project.Dao.PersonDao;
import com.redis.api.redis_project.Entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonDao personDao;


    @PostMapping("/add")
    public  Person add(@RequestBody Person person){
        return personDao.save(person);
    }

    @GetMapping("/id/{id}")
    public Person getPerson(@PathVariable String id){
        return personDao.getPerson(id);
    }
    @GetMapping
    public Map<Object,Object> getAll(){
        return personDao.getAllPersons();
    }

    @PutMapping("/update/{id}")
    public Person update(@PathVariable String id, @RequestBody Person person){
        return personDao.updatePerson(person);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id){
         personDao.delete(id);
    }


}
