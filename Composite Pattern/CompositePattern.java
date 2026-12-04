/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.compositepattern;

/**
 *
 * @author nitunkrishna
 */
import java.util.*;

interface Task
{
    void execute();
}

class SimpleTask implements Task
{
    String name;
    SimpleTask(String name)
    {
        this.name=name;
    }

    public void execute()
    {
        System.out.println("Executing: " + name);
    }
}

class TaskGroup implements Task
{
    String name;
    List<Task> tasks=new ArrayList<>();

    TaskGroup(String name)
    {
        this.name=name;
    }

    void add(Task t)
    {
        tasks.add(t);
    }

    public void execute()
    {
        System.out.println("\n" + name);

        for(int i=0; i<tasks.size(); i++)
        {
            tasks.get(i).execute();
        }
    }
}

public class CompositePattern
{
    public static void main(String[] args)
    {
        TaskGroup task=new TaskGroup("Software Development");

        TaskGroup plan=new TaskGroup("Planning");
        plan.add(new SimpleTask("Requirement Analysis"));
        plan.add(new SimpleTask("Project Design"));

        TaskGroup develop=new TaskGroup("Development");
        develop.add(new SimpleTask("Backend Development"));
        develop.add(new SimpleTask("Frontend Development"));

        task.add(plan);
        task.add(develop);
        task.add(new SimpleTask("Testing"));
        task.add(new SimpleTask("Deployment"));

        task.execute();
    }
}