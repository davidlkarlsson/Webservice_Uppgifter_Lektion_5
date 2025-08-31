package com.david.WebService_Uppgifter_Lektion_5.services;

import com.david.WebService_Uppgifter_Lektion_5.models.CustomUser;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<CustomUser> users =  new ArrayList<CustomUser>(

            List.of(

                    new CustomUser(1, "Jonny", "jonnybravo", true),
                    new CustomUser(2,"Johanna", "superpassword", true),
                    new CustomUser(3, "Jonas", "145JklOp", true),
                    new CustomUser(4, "David", "david123", true),
                    new CustomUser(5, "Karl", "klskdlkf", true)
            )
    );

    public List<CustomUser> getCustomUsers() {

        return new ArrayList<>(users);
    }

    public CustomUser getCustomUserById(int id) {

        for (CustomUser user : users) {

            if (user.id() == id) {
                return user;
            }
        }
        return null;
    }

    public boolean deleteUserById(int id) {

        return users.removeIf(user -> user.id() == id);
    }
}
