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
    
    Car(CarBuilder builder)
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

class CarBuilder
{
    String model;
    String engine;
    boolean sunroof;
    
    CarBuilder setModel(String model)
    {
        this.model=model;
        return this;
    }

    CarBuilder setEngine(String engine)
    {
        this.engine=engine;
        return this;
    }

    CarBuilder setSunroof(boolean sunroof)
    {
        this.sunroof=sunroof;
        return this;
    }

    Car build()
    {
        return new Car(this);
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

        System.out.println("Do you want Sunroof?:\n1. Yes\n2. No ");
        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();
        boolean sunroof=(choice==1);

        Car c1=new CarBuilder()
            .setModel(model)
            .setEngine(engine)
            .setSunroof(sunroof)
            .build();

        c1.display();
        sc.close();
    }
}