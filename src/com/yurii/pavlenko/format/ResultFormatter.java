package com.yurii.pavlenko.format;

import com.yurii.pavlenko.print.ConsolePrinter;

/**
 * ResultFormatter: Responsible for building the final squad report.
 */
public class ResultFormatter {
    public static void showFinalLineup(int[] original, int[] modified) {

        // Formatting Layer: Concatenate player numbers with a space
        // Adds a border and header decoration
        String reportLine = "│---------   Report   ----------│";
        String dubleLLine = "=================================";
        String originalReport = "│ The values that were set: " + original[0] + " " + original[1] + " │";
        String modifiedReport = "│  Values after processing: " + modified[0] + " " + modified[1] + " │";

        ConsolePrinter.print(dubleLLine);
        ConsolePrinter.print(reportLine);
        ConsolePrinter.print(dubleLLine);
        ConsolePrinter.print(originalReport);
        ConsolePrinter.print(modifiedReport);
        ConsolePrinter.print(dubleLLine);
    }
}