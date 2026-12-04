/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.adapterpattern;

/**
 *
 * @author nitunkrishna
 */
interface WeatherService
{
    String getWeather();
}

class OpenWeather
{
    public String getData()
    {
        return "Dhaka, 30.5°C, 70%";
    }
}

class AccuWeather
{
    public String fetchData()
    {
        return "Dhaka | 32.0°C | 65%";
    }
}

class OpenWeatherAdapter implements WeatherService
{
    OpenWeather open;

    OpenWeatherAdapter(OpenWeather open)
    {
        this.open=open;
    }

    @Override
    public String getWeather()
    {
        return open.getData();
    }
}

class AccuWeatherAdapter implements WeatherService
{
    AccuWeather accu;

    AccuWeatherAdapter(AccuWeather accu)
    {
        this.accu=accu;
    }

    @Override
    public String getWeather()
    {
        String data=accu.fetchData();
        String[] values = data.split("\\|");

        return values[0].trim() + ", " + values[1].trim() + ", " + values[2].trim();
    }
}

public class AdapterPattern
{
    public static void main(String[] args)
    {
        WeatherService weather;

        OpenWeather open=new OpenWeather();
        weather=new OpenWeatherAdapter(open);

        System.out.println("OpenWeather:");
        System.out.println(weather.getWeather());

        AccuWeather accu=new AccuWeather();
        weather=new AccuWeatherAdapter(accu);

        System.out.println("\nAccuWeather:");
        System.out.println(weather.getWeather());
    }
}