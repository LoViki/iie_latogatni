/*
* File: City.java
* Author: Lovas Viktor
* Copyright: 2026, Lovas Viktor
* Group: Szoft II-E
* Date: 2026-12-22
* Github: https://github.com/LoViki/iie_latogatni.git
* Licenc: MIT
*/

package com.example;

public class City {
    private String name;
    private String county;
    private double area;
    private int population;

    public City() {
    }

    public City(String name, String county, double area, int population) {
        this.name = name;
        this.county = county;
        this.area = area;
        this.population = population;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

}


