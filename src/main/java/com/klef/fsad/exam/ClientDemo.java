package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner
{
  @PersistenceContext
  private EntityManager em;

  @Override
  @Transactional
  public void run(String... args)
  {

    Project p = new Project("Project1","Sample Project",new Date(),"Active");
    em.persist(p);

    int id = p.getId();
    System.out.println("Inserted ID = " + id);
    Project p2 = em.find(Project.class,id);

    System.out.println(p2.getId()+" "+p2.getName()+" "+p2.getStatus());
  }
}