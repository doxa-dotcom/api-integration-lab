package com.doxa.apiintegration;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Company {
    private String name;

    public Company(){
    }

    public String getName(){
        return name;
    }

    public void SetName(String name){
        this.name = name;
    }
}
