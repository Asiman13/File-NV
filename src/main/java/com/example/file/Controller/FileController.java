package com.example.file.Controller;

import com.example.file.entity.File;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class FileController {
    private List<File> files=new ArrayList<>();
    private Long id=0L;
    @GetMapping("/get")
    public List<File> getAllNote(){
        return files;
    }
    @PostMapping("/post")
    public File add(@RequestBody File file){
        file.setId(id++);
        files.add(file);
        return file;
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        for(int i=0;i<files.size();i++){
            if (files.get(i).getId().equals(id)){
                files.remove(id);
            }
        }
        System.out.println("Succesfully deleted!");
    }
}
