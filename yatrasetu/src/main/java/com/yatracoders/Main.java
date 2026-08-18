package com.yatracoders;

import com.yatracoders.view.brand.BrandApp;
import com.yatracoders.view.traveler.TravelerDashboard;
import com.yatracoders.view.traveler.TravelerDashboardPreview;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(TravelerDashboardPreview.class, args);
    }
}