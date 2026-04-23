/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.resource;
import com.example.dao.GenericDAO;
import com.example.dao.MockDatabase;
import com.example.model.Room;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.ArrayList;

import com.example.exception.DataNotFoundException;
import com.example.exception.LinkedResourceNotFoundException;
import com.example.exception.RoomNotEmptyException;
import com.example.exception.SensorUnavailableException;

@Path("/rooms")
public class SensorRoomResource {
    private GenericDAO<Room> roomDAO = new GenericDAO<>(MockDatabase.ROOMS);
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Room>getAllRooms(){
        return roomDAO.getAll();
    }
    
    @GET
    @Path("/{roomId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Room getRoomById(@PathParam("roomId")String id){
        Room room = roomDAO.getById(id);
        if (room == null){
            throw new DataNotFoundException("Room with Id: "+ id +" not found.");
        }
        return roomDAO.getById(id);
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addRoom(Room room){
        roomDAO.add(room);
    }
    
    @PUT
    @Path("/{roomId}")
    @Consumes(MediaType.APPLICATION_JSON)
    public void updateRoom(@PathParam("roomId")String id, Room updatedRoom){
        Room existingRoom = roomDAO.getById(id);
        if (existingRoom == null){
            throw new DataNotFoundException("Room with Id: "+ id +" not found.");
        }
        updatedRoom.setId(id);
        roomDAO.update(updatedRoom);
    }
    
    @DELETE
    @Path("/{roomId}")
    public void deleteRoom(@PathParam("roomId")String id){
        Room existingRoom = roomDAO.getById(id);
        if (existingRoom == null){
            throw new DataNotFoundException("Room with Id: "+ id +" not found.");
        }
        roomDAO.delete(id);
    }
    
    @GET
    @Path("/sensors/{sensorId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Room> getRoomsBySensor(@PathParam("sensorId")String sensorId){
        List<Room> roomsBySensor = new ArrayList<>();
        List<Room> allRooms = roomDAO.getAll();
        
        for(Room room: allRooms){
            if(room.getSensorIds().toString().equals(sensorId)){
                roomsBySensor.add(room);
            }
        }
        if(roomsBySensor.isEmpty()){
            throw new DataNotFoundException("No Rooms found for sensorId: "+ sensorId);
        }
        return roomsBySensor;
    }
}
