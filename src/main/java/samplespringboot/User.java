package samplespringboot;

import tools.jackson.databind.annotation.JsonSerialize;

import java.util.UUID;

@JsonSerialize
public class User {

    public String id;

    public String name;
    public  String  UUID;
}

//record User(String id, String name){}


