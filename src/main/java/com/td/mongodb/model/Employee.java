package com.td.mongodb.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "emp")
@Getter
@Setter
public class Employee {
    @Id
    public Integer id;
    public String name;
    public String dept;

}
