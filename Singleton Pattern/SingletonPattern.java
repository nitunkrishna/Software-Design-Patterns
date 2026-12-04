/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.singletonpattern;

/**
 *
 * @author nitunkrishna
 */
class Logger
{
    private static Logger instance;

    private Logger()
    {
        System.out.println("Logger instance created!");
    }

    public static Logger getInstance()
    {
        if(instance==null)
            instance=new Logger();
        return instance;
    }

    public void log(String message)
    {
        System.out.println("LOG: " + message);
    }
}

public class SingletonPattern
{
    public static void main(String[] args)
    {
        Logger l1=Logger.getInstance();
        Logger l2=Logger.getInstance();
        Logger l3=Logger.getInstance();

        l1.log("Application started.");
        l2.log("User logged in.");
        l3.log("Application running.");

        System.out.println(l1==l2);
        System.out.println(l2==l3);
    }
}