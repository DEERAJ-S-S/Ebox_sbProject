package com.example.demo.Controller;

import com.example.demo.Entity.TableEntity;
import com.example.demo.Service.SService;
import jakarta.persistence.Table;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/deeraj")
public class CController {
    @Autowired
    SService ss;
    @PostMapping("/posts")
    public TableEntity method(@RequestBody TableEntity tdetail){
        return ss.method1(tdetail);
    }
    @GetMapping("/gets")
    public List<TableEntity> method2(){
        return ss.method2();
    }
    @GetMapping("/getid/{ids}")
    public Optional<TableEntity> method3(@PathVariable (value = "ids") int id){
        return ss.method3(id);
    }
    @DeleteMapping("/deleteid/{ids}")
    public void method4(@PathVariable (value = "ids") int id){
         ss.method4(id);
    }
    @DeleteMapping("/deleteAll")
    public  void method5(){
        ss.method5();
    }
    @PutMapping("/update/{id}")
    public  TableEntity method6(@RequestBody TableEntity tdetail,@PathVariable(value = "id") int id){
        return ss.method6(id,tdetail);
    }
}
