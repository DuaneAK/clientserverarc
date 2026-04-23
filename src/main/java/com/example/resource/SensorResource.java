/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.resource;
import com.example.dao.GenericDAO;
import com.example.dao.MockDatabase;
import com.example.model.Room;
import com.example.model.Sensor;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

import com.example.exception.DataNotFoundException;
import com.example.exception.LinkedResourceNotFoundException;
import com.example.exception.RoomNotEmptyException;
import com.example.exception.SensorUnavailableException;


@Path("/sensors")
public class SensorResource {
    private GenericDAO<Sensor> sensorDAO = new GenericDAO<>(MockDatabase.SENSORS);
    private GenericDAO<Room> roomDAO = new GenericDAO<>(MockDatabase.ROOMS);
            
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor>getAllSensors(){
        return sensorDAO.getAll();
    }
    
    @GET
    @Path("/{sensorId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Sensor getSensorById(@PathParam("sensorId")String id){
        Sensor sensor = sensorDAO.getById(id);
        if(sensor == null){
        throw new DataNotFoundException("Sensor with Id: "+ id +" not found.");
        }
        return sensorDAO.getById(id);
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addSensor(Sensor sensor, String id){
        Sensor existingSensor = sensorDAO.getById(id);
        if(existingSensor.getRoomId() == null){
            throw new LinkedResourceNotFoundException("Sensor with id: "+id+" has no assigned room.");
        }
        if("MAINTENANCE".equals(existingSensor.getStatus())){
            throw new SensorUnavailableException("Sensor with id: "+id+" is disconnected and connet except new readings");
        }
        sensorDAO.add(sensor);
    }
    
    @PUT
    @Path("/{sensorId}")
    @Consumes(MediaType.APPLICATION_JSON)
    public void updateSensor(@PathParam("sensorId")String id, Sensor updatedSensor){
        Sensor existingSensor = sensorDAO.getById(id);
        if(existingSensor == null){
            throw new DataNotFoundException("Sensor with Id: "+ id +" not found.");
        }
        updatedSensor.setId(id);
        sensorDAO.update(updatedSensor);
    }
    
    @DELETE
    @Path("/{sensorId}")
    public void deleteSensor(@PathParam("sensorId")String id){
        Sensor existingSensor = sensorDAO.getById(id);
        if(existingSensor == null){
            throw new DataNotFoundException("Sensor with Id: "+ id +" not found.");
        }
        if (existingSensor.getRoomId()!= null){
            throw new RoomNotEmptyException("Sensor with Id:" + id +"is not empty");
        }
        sensorDAO.delete(id);
    }
    
//    @GET
//    @Path("/rooms/{roomId}")
//    @Produces(MediaType.APPLICATION_JSON)
//    public List<Sensor> getSensorByRoom(@PathParam("roomId")String roomId){
//        List<Sensor> sensorsByRoom = new ArrayList<>();
//        List<Sensor> allSensors = sensorDAO.getAll();
//        
//        for(Sensor sensor: allSensors){
//            if(sensor.getRoomId().equals(roomId)){
//                sensorsByRoom.add(sensor);
//            }
//        }
//        if(sensorsByRoom.isEmpty()){
//            throw new DataNotFoundException("No sensors found for roomId: "+ roomId);
//        }
//        return sensorsByRoom;
//    }
    
    @GET
    @Path("/{sensorId}/rooms}")
    @Produces(MediaType.APPLICATION_JSON)
    public String getRoomsForSensor(@PathParam("sensorId")String id){
        Sensor sensor = sensorDAO.getById(id);
        if(sensor == null){
            throw new DataNotFoundException("Sensor with Id: "+ id +" not found.");
        }
        
        String roomId = "LIB-301";
        Room selectedRoom = roomDAO.getById(roomId);
        
        if(selectedRoom != null){
            return "{\"room\": \"}" + selectedRoom.getName();
        }
        throw new DataNotFoundException("Room with ID " + roomId + " not found.");
    }
}
