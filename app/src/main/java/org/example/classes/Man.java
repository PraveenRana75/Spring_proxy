package org.example.classes;

public class Man implements Persion{

    private String name;
    private String age;
    private String city;
    private String country;

    public Man(String name, String age, String city, String country) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.country = country;
    }

    @Override
    public void introduce(String name) {
        System.out.println("Hello, my name is " + this.name );

    }

    @Override
    public void sayAge(String age) {
        System.out.println("I am " + this.age + " years old.");

    }

    @Override
    public void saywharefrom(String city, String country) {
        System.out.println("I am from " + this.city + ", " + this.country + ".");

    }
}
