package com.example.grade;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/grade")
public class GradeController {

    @Autowired
    private GradeRepository gr;

    @PostMapping
    public Grade create(@RequestBody Grade g){
        return gr.save(g);
    }

    @GetMapping
    public List<Grade> readAll(){
        return gr.findAll();
    }

    @GetMapping("/{id}")
    public Grade readOne(@PathVariable String id){
        return gr.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Grade update(@PathVariable String id, @RequestBody Grade g){
        g.setSid(id);
        return gr.save(g);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id){
        gr.deleteById(id);
        return "deleted witb ID"+id;
    }


    
}
