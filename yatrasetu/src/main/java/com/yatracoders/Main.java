package com.yatracoders;

import com.yatracoders.view.Login;


public class Main {
    
    public static void main(String[] args) {

        try {
            Class.forName("com.yatracoders.config.FirebaseConfig");
        }
        catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        javafx.application.Application.launch(Login.class, args);
    }
}
