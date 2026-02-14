package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.DataInitializer;

/**
 * FootballApp: Entry point for the team lineup management system.
 */
public class FootballApp {
    public static void main(String[] args) {
        // Trigger the lineup management session
        DataInitializer.initSquadSwap();
    }
}