package org.example.studentdetails.service;


import org.example.studentdetails.entity.SEntity;
import org.example.studentdetails.repo.SRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SService {

    @Autowired
    private SRepo repo;

    public SEntity storeData(SEntity S){
        if(S.getAge()>0){
            return repo.save(S);
        }
        else{
            return null;
        }

    }

    public List<SEntity> findAll() {
        return repo.findAll();
    }
}
