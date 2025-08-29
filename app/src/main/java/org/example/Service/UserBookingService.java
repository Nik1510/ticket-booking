package org.example.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Ticket;
import org.example.entities.User;
import org.example.util.UserServiceUtil;

import java.io.IOException;
import java.util.*;
import java.io.File;

public class UserBookingService {
    private User user;

    private List<User> userList;
    private ObjectMapper objectMapper = new ObjectMapper(); // this is used to map the object in the json file


    private static final String Users_Path ="app/src/main/java/org/example/localDb.user/users.json";



    public UserBookingService(User user1) throws IOException {
        this.user = user1;
        File users = new File(Users_Path);
        userList  = objectMapper.readValue(users,new TypeReference<List<User>>() {});
    }

    public Boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user1.getPassword());
        }).findFirst();
        return foundUser.isPresent();
    }
    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException{
        File usersFile = new File(Users_Path);
        /* serialization */
        objectMapper.writeValue(usersFile,userList);
    }
    public void fetchBooking(){
        user.printTicket();
    }
    public Boolean cancelBooking(String ticketId){
            List<Ticket> tickets = user.getTicketsBooked();

            //   i will find the ticket;
        Optional<Ticket> ticketToCancel = tickets.stream().
                filter(ticket -> ticketId.equals(ticket.getTicketId()))
                .findFirst();

        if (ticketToCancel.isPresent()){
            tickets.remove(ticketToCancel.get());
            System.out.println("Booking cancelled successfully for ticket:"+ticketId);
            return Boolean.TRUE;
        }else{
            System.out.println("Ticket Not found"+ticketId);
            return Boolean.FALSE;
        }

    }
}
