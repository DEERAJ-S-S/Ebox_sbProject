package com.example.demo.Service;

import com.example.demo.Entity.TableEntity;
import com.example.demo.Repo.JpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SService {
    @Autowired
    JpaRepo jps;
    public TableEntity method1(TableEntity datas){
        return jps.save(datas);
    }
    public List<TableEntity> method2(){
        return jps.findAll();

    }
    public Optional<TableEntity> method3(int id){
        return jps.findById(id);

    }
    public void method4(int id){
         jps.deleteById(id);
    }
    public void method5(){
        jps.deleteAll();
    }
    public  TableEntity method6(int id,TableEntity newData){
        TableEntity oldData=jps.findById(id).orElseThrow(()->new NullPointerException("Null pointer exception"));
        oldData.setName(newData.getName());
        oldData.setName(newData.getName());
        oldData.setDepartment(newData.getDepartment());
        oldData.setTravel(newData.getTravel());
        oldData.setEmail(newData.getEmail());
        oldData.setAge(newData.getAge());
        oldData.setAddress(newData.getAddress());
        return jps.save(oldData);

    }


}
