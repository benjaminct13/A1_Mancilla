package com.example.demo.Repository;

import com.example.demo.Model.Auditoria;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AuditoriaRepository {

    private List<Auditoria> logs = new ArrayList<>();

    public void save(Auditoria auditoria) {
        logs.add(auditoria);
        System.out.println(auditoria);
    }
}