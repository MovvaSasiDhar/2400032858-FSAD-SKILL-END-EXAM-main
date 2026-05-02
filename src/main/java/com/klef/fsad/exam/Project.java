package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Project
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  private String name;
  private String description;

  
  private Date date;

  private String status;

  public Project(){}

  public Project(String name,String description,Date date,String status)
  {
    this.name=name;
    this.description=description;
    this.date=date;
    this.status=status;
  }

  public int getId(){return id;}
  public String getName(){return name;}
  public String getDescription(){return description;}
  public Date getDate(){return date;}
  public String getStatus(){return status;}
}