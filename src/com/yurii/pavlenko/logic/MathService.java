package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.format.ResultFormatter;

/**
 * MathService: Handles the logic of player repositioning.
 */
public class MathService {
    /**
     * Orchestrates the swap and passes the updated squad to formatting.
     */
    public static void executeLineupChange(int[] squad) {
        // Perform the swap
        swapPlayerNumbers(squad);
    }

    /**
     * Swaps the first and second elements of the array.
     * Uses a temporary variable to prevent data loss.
     * @param teamLineup The array representing the player lineup.
     */
    public static void swapPlayerNumbers(int[] teamLineup) {
        // Only proceed if there are at least two players
        if (teamLineup.length >= 2) {
            int temp = teamLineup[0];   // Save value of first player
            teamLineup[0] = teamLineup[1]; // Overwrite first with second
            teamLineup[1] = temp;       // Overwrite second with saved value
        }
    }
}