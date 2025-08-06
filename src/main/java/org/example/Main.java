package org.example;


import com.google.gson.Gson;

import java.util.Arrays;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person person = new Person("Maryna", "Bandolko");
        Gson gson = new Gson();
        String json = gson.toJson(person);
        System.out.println(json);
    }
}