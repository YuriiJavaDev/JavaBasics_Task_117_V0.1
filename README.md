# Football Team Lineup Manager (JavaBasics_Task_117_V0.1)

## 📖 Description
This project simulates a real-time lineup management tool for a football manager. It demonstrates the fundamental algorithm for swapping two values within an array reference, ensuring that positional changes made in the logic layer persist throughout the application's lifecycle.

## 📋 Requirements Compliance
**Implement a player swapping system using array reference manipulation.**

**Requirements:**
- Application entry: `FootballApp`.
- Initial squad: `playerSquad = {7, 9}` provided by `DataInitializer`.
- Logic: `swapPlayerNumbers` method to exchange the first and second array elements.
- Formatting: `ResultFormatter` generates a readable output of information, formatted as a table with a header and borders..

## 🚀 Architectural Stack
- **Temporary Storage Pattern**: Using a `temp` variable to facilitate a safe exchange of values between array indices.
- **Reference Integrity**: Leveraging Java's ability to modify heap-allocated arrays through method parameters.

## 🏗️ Implementation Details
- **Swapping Algorithm**: The `MathService` saves the first element, reassigns the first index to the value of the second, and then applies the saved value to the second index.
- **Data Pipeline**: `Init` -> `Logic` -> `Format` -> `Print`.

## 📋 Expected result
```text
=================================
│---------   Report   ----------│
=================================
│ The values that were set: 7 9 │
│  Values after processing: 9 7 │
=================================
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │    └── FootballApp.java       # Orchestrator
                    ├── init/
                    │    └── DataInitializer.java   # Data Provider
                    ├── logic/
                    │    └── MathService.java       # Swapping Logic
                    ├── format/
                    │    └── ResultFormatter.java   # Display Logic
                    └── print/
                         └── ConsolePrinter.java    # Output Provider

Code
```java
package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.format.ResultFormatter;

public class MathService {

    public static void executeLineupChange(int[] squad) {
        swapPlayerNumbers(squad);
    }

    public static void swapPlayerNumbers(int[] teamLineup) {

        if (teamLineup.length >= 2) {
            int temp = teamLineup[0];
            teamLineup[0] = teamLineup[1];
            teamLineup[1] = temp;
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
