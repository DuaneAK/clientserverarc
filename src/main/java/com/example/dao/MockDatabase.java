/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.dao;

import com.example.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/**
 *
 * @author duane
 */
public class MockDatabase {
    public static final List<Room> ROOMS = new ArrayList<>();
    public static final List<Sensor> SENSORS = new ArrayList<>();
    public static final List<SensorReading> SENSORREADINGS = new ArrayList<>();
    static{
        //initialise campus rooms
        ROOMS.add(new Room("LIB-301", "Libary Queit Study", 32));
        ROOMS.add(new Room("LIB-302", "Libary Computer Lab", 16));
        ROOMS.add(new Room("CLG-42", "Ground Computer Lab", 16));
    }
    
    //initialise campus sensors
    static{
       SENSORS.add(new Sensor("TEMP-001","Temperature","ACTIVE",25.0,ROOMS.get(0).toString()));
       SENSORS.add(new Sensor("TEMP-002","Occupancy","MAINTENANCE",0.0,ROOMS.get(1).toString()));
       SENSORS.add(new Sensor("TEMP-003","C02","OFFLINE",0.04,null));
    }
    //initialise campus Sensor Readings
    static{
        SENSORREADINGS.add(new SensorReading(UUID.randomUUID().toString(),1776936205,10.0));
        SENSORREADINGS.add(new SensorReading(UUID.randomUUID().toString(),1776936358,8.0));
        SENSORREADINGS.add(new SensorReading(UUID.randomUUID().toString(),1776936299,5.0));
    }
}
