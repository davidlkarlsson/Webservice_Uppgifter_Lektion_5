package com.david.WebService_Uppgifter_Lektion_5.models;

public record CustomUser(

        int id,
        String username,
        String password,
        boolean isEnabled
) {
}
