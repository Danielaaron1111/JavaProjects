void main() {
    IO.println("=== IF STATEMENTS ===\n");

    // Simple if-else (exactly like C# and JavaScript)
    int age = 20;

    if (age >= 18) {
        IO.println("You are an adult");
    } else {
        IO.println("You are a minor");
    }

    // Multiple conditions with else if
    int grade = 85;

    if (grade >= 90) {
        IO.println("Grade: A");
    } else if (grade >= 80) {
        IO.println("Grade: B");
    } else if (grade >= 70) {
        IO.println("Grade: C");
    } else if (grade >= 60) {
        IO.println("Grade: D");
    } else {
        IO.println("Grade: F");
    }

    // Logical operators
    boolean hasLaptop = true;
    boolean hasInternet = true;

    if (hasLaptop && hasInternet) {  // AND operator
        IO.println("You can code from home!");
    }

    boolean isWeekend = false;
    boolean isHoliday = false;

    if (isWeekend || isHoliday) {  // OR operator
        IO.println("No school today!");
    } else {
        IO.println("Time to study!");
    }

    // NOT operator
    boolean isRaining = false;
    if (!isRaining) {  // ! means NOT
        IO.println("Good weather for a walk");
    }


    IO.println("\n=== FOR LOOPS ===\n");

    // Classic for loop (same as C#, JavaScript)
    IO.println("Counting 1 to 5:");
    for (int i = 1; i <= 5; i++) {
        IO.println("i = " + i);
    }

    // Counting down
    IO.println("\nCountdown:");
    for (int i = 5; i >= 1; i--) {
        IO.println(i);
    }
    IO.println("Blast off!");

    // Step by 2
    IO.println("\nEven numbers 0 to 10:");
    for (int i = 0; i <= 10; i += 2) {
        IO.println(i);
    }


    IO.println("\n=== WHILE LOOPS ===\n");

    // While loop - runs while condition is true
    int count = 1;
    IO.println("While loop counting to 5:");
    while (count <= 5) {
        IO.println("Count: " + count);
        count++;  // Same as count = count + 1
    }

    // Do-while loop - runs at least once
    int number = 10;
    IO.println("\nDo-while example:");
    do {
        IO.println("Number: " + number);
        number--;
    } while (number > 5);


    IO.println("\n=== SWITCH STATEMENT ===\n");

    // Switch statement - like a multi-way if
    int dayOfWeek = 3;
    String dayName;

    switch (dayOfWeek) {
        case 1:
            dayName = "Monday";
            break;  // IMPORTANT: break stops the switch
        case 2:
            dayName = "Tuesday";
            break;
        case 3:
            dayName = "Wednesday";
            break;
        case 4:
            dayName = "Thursday";
            break;
        case 5:
            dayName = "Friday";
            break;
        case 6:
            dayName = "Saturday";
            break;
        case 7:
            dayName = "Sunday";
            break;
        default:
            dayName = "Invalid day";
            break;
    }

    IO.println("Day " + dayOfWeek + " is " + dayName);

    // Modern switch expression (Java 14+)
    String day = switch (dayOfWeek) {
        case 1 -> "Monday";
        case 2 -> "Tuesday";
        case 3 -> "Wednesday";
        case 4 -> "Thursday";
        case 5 -> "Friday";
        case 6 -> "Saturday";
        case 7 -> "Sunday";
        default -> "Invalid day";
    };

    IO.println("Using modern switch: " + day);


    IO.println("\n=== BREAK AND CONTINUE ===\n");

    // Break - exits the loop immediately
    IO.println("Finding first number divisible by 7:");
    for (int i = 1; i <= 100; i++) {
        if (i % 7 == 0) {
            IO.println("Found: " + i);
            break;  // Stop the loop
        }
    }

    // Continue - skips to next iteration
    IO.println("\nOdd numbers from 1 to 10:");
    for (int i = 1; i <= 10; i++) {
        if (i % 2 == 0) {  // If even
            continue;  // Skip this iteration
        }
        IO.println(i);
    }


    IO.println("\n=== NESTED LOOPS ===\n");

    // Multiplication table
    IO.println("3x3 Multiplication Table:");
    for (int i = 1; i <= 3; i++) {
        for (int j = 1; j <= 3; j++) {
            IO.println(i + " x " + j + " = " + (i * j));
        }
    }
}