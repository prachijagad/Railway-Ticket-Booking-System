package ticket.booking.services;
import ticket.booking.Utils.UserServiceUtil;
import java.io.File;
import java.io.IOException;
import java.util.*;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticket.booking.entities.Ticket;
import ticket.booking.entities.User;

public class UserBookingService {
    private User user;

    private List<User> userList;

    private ObjectMapper objMapper = new ObjectMapper();

    private static final String USERS_PATH = "app/src/main/java/ticket/booking/localDB/users.json";

    public UserBookingService(User user1) throws StreamReadException, DatabindException, IOException{
        this.user = user1; 
        File users = new File(USERS_PATH);
        userList = objMapper.readValue(users, new TypeReference<List<User>>(){} );
    }

    public boolean signup(User user){
        try{
            userList.add(user);
            saveUserListToFile();
            return Boolean.TRUE;
        } catch(Exception e){
            return Boolean.FALSE;
        }
    }

    public void saveUserListToFile() throws IOException{
        File file = new File(USERS_PATH);
        objMapper.writeValue(file, userList);
        //serialization of Object(User)-->json format
    }

    public boolean login(User user){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
            }).findFirst();
            return foundUser.isPresent();
    }

    public void fetchBookings(){
        user.printTickets();
    }

    public boolean cancelBooking(String ticketId){
        try {
        List<Ticket> info = user.getTicketsBooked();
        Iterator<Ticket> it = info.iterator();
        while(it.hasNext()){
            Ticket ticket = it.next();
            if(ticket.getTicketId().equals(ticketId)){
                it.remove();
                saveUserListToFile();
                return true;
            }
        }}
        catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

} 