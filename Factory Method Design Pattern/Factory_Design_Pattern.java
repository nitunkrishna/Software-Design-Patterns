/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.factory_design_pattern;

/**
 *
 * @author nitunkrishna
 */
import java.util.Scanner;

interface Vehicle
{
    void drive();
}

class Car implements Vehicle
{
    public void drive()
    {
        System.out.println("Driving Car");
    }
}

class Bike implements Vehicle
{
    public void drive()
    {
        System.out.println("Riding Bike");
    }
}

class VehicleFactory
{
    public static Vehicle GetVehicle(String type)
    {
        if(type.equalsIgnoreCase("car"))
        {
            return new Car();
        } 
        else if(type.equalsIgnoreCase("bike"))
        {
            return new Bike();
        }
        return null;
    }
}

public class Factory_Design_Pattern
{
    public static void main(String[] args)
    {
        Vehicle v;
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter:\n1. Car\n2. Bike");
        System.out.print("Enter your choice: ");
        int n=sc.nextInt();
        
        if(n==1)
        {
            v=VehicleFactory.GetVehicle("car");
        }
        else if(n==2)
        {
            v=VehicleFactory.GetVehicle("bike");
        }
        else
        {
            System.out.println("Enter a valid choice!!");
            return;
        }
        v.drive();
        sc.close();
    }
}