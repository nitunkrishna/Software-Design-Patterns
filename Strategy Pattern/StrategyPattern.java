/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.strategypattern;

/**
 *
 * @author nitunkrishna
 */
import java.util.Scanner;

interface PaymentStrategy
{
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class PayPalPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using PayPal.");
    }
}

class CryptoPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using Cryptocurrency.");
    }
}

class PaymentProcessor
{
    private PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy)
    {
        this.strategy=strategy;
    }

    public void processPayment(double amount)
    {
        strategy.pay(amount);
    }
}

public class StrategyPattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter payment amount: ");
        double amount=sc.nextDouble();

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. PayPal");
        System.out.println("3. Cryptocurrency");

        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();

        PaymentProcessor processor;

        if(choice==1)
            processor=new PaymentProcessor(new CreditCardPayment());
        else if(choice==2)
            processor=new PaymentProcessor(new PayPalPayment());
        else if(choice==3)
            processor=new PaymentProcessor(new CryptoPayment());

        else
        {
            System.out.println("Enter Correct Method");
            return;
        }
        processor.processPayment(amount);

        sc.close();
    }
}