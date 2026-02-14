package com.yurii.pavlenko.init;

import com.yurii.pavlenko.format.ResultFormatter;
import com.yurii.pavlenko.logic.MathService;

/**
 * DataInitializer: Provides the initial player squad data.
 */
public class DataInitializer {
    public static void initSquadSwap() {
        // Initial lineup: Player #7 and Player #9
        int[] playerSquad = {7, 9};
        // Create a copy of the original array
        int[] originalSquad = playerSquad.clone();

        // Pass the array to the logic layer for processing
        MathService.executeLineupChange(playerSquad);
        // We pass both arrays to the formatting level for processing.
        ResultFormatter.showFinalLineup(originalSquad, playerSquad);
    }
}