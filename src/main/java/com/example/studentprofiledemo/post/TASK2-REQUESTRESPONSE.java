//Where you are having getter,setter -you can call that file as "model class"
//inside model-we'll have "controller" which is responsible for handling http methods
//inside controller we have "service"-handles logical part
package com.example.studentprofiledemo.post;

public class UserProfile {
    private int id;
    private String name;
    private String department;
    //Getters and setters
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getDept(){
        return department;
    }
    public void setDepartment(String department){
        this.department=department;
    }
}
