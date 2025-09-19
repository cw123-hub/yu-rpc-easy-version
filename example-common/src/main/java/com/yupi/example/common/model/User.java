package com.yupi.example.common.model;


import java.io.Serializable;

/**
 * @author cw
 * @description
 * @create 2025-09-15 15:35
 **/
public class User implements Serializable {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
