/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.builderpattern;

/**
 *
 * @author nitunkrishna
 */
import java.util.Scanner;

class Car
{
    String model;
    String engine;
    boolean sunroof;

    Car(ConcreteCarBuilder builder)
    {
        this.model=builder.model;
        this.engine=builder.engine;
        this.sunroof=builder.sunroof;
    }

    void display()
    {
        System.out.println("Model: " + model);
        System.out.println("Engine: " + engine);
        System.out.println("Sunroof: " + sunroof);
        System.out.println("-------------------");
    }
}

interface CarBuilder
{
    CarBuilder setModel(String model);
    CarBuilder setEngine(String engine);
    CarBuilder setSunroof(boolean sunroof);
    Car build();
}

class ConcreteCarBuilder implements CarBuilder
{
    String model;
    String engine;
    boolean sunroof;

    public CarBuilder setModel(String model)
    {
        this.model=model;
        return this;
    }

    public CarBuilder setEngine(String engine)
    {
        this.engine=engine;
        return this;
    }

    public CarBuilder setSunroof(boolean sunroof)
    {
        this.sunroof=sunroof;
        return this;
    }

    public Car build()
    {
        return new Car(this);
    }
}

class CarDirector
{
    Car constructCar(CarBuilder builder, String model, String engine, boolean sunroof)
    {
        return builder
            .setModel(model)
            .setEngine(engine)
            .setSunroof(sunroof)
            .build();
    }
}

public class BuilderPattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Car Model: ");
        String model=sc.nextLine();

        System.out.print("Enter Engine Type: ");
        String engine=sc.nextLine();

        System.out.println("Do you want Sunroof?:\n1. Yes\n2. No");
        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();

        boolean sunroof=(choice==1);

        CarBuilder builder=new ConcreteCarBuilder();

        CarDirector director=new CarDirector();

        Car c1=director.constructCar(builder, model, engine, sunroof);

        c1.display();
        sc.close();
    }
}