package com.yatracoders;

import com.yatracoders.view.HomeStage;

import javafx.application.Application;


public class Main {
    
    public static void main(String[] args) {

        try {
            Class.forName("com.yatracoders.config.FirebaseConfig");
        }
        catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Application.launch(HomeStage.class, args);
    }
}
