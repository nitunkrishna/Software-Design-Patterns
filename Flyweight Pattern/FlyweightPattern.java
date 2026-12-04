/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.flyweightpattern;

/**
 *
 * @author nitunkrishna
 */
import java.util.*;

class RoomType
{
    String type;
    double price;

    RoomType(String type, double price)
    {
        this.type=type;
        this.price=price;
    }

    void display(int roomNumber, boolean available)
    {
        System.out.println("Room: " + roomNumber);
        System.out.println("Type: " + type);
        System.out.println("Price: " + price);
        System.out.println("Available: " + available);
        System.out.println();
    }
}

class RoomFactory
{
    static ArrayList<RoomType> rooms=new ArrayList<>();

    RoomType getRoom(String type, double price)
    {
        for(int i=0; i<rooms.size(); i++)
        {
            if(rooms.get(i).type.equals(type) && rooms.get(i).price==price)
                return rooms.get(i);
        }

        RoomType newRoom=new RoomType(type, price);
        rooms.add(newRoom);

        return newRoom;
    }
}

public class FlyweightPattern
{
    public static void main(String[] args)
    {
        RoomFactory factory = new RoomFactory();
        
        RoomType r1=factory.getRoom("Standard", 2000);
        RoomType r2=factory.getRoom("Standard", 2000);
        RoomType r3=factory.getRoom("Deluxe", 3500);

        r1.display(101, true);
        r2.display(102, false);
        r3.display(201, true);

        System.out.println(r1==r2);
    }
}