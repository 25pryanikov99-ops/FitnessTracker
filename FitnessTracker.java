import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class FitnessTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Profile input and validation
        System.out.println("Write your name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.println("Name cannot be empty! Write your name: ");
            name = scanner.nextLine().trim();
        }

        int age = 0;
        while (age < 14 || age > 100) {
            System.out.println("Write your age (14-100): ");
            age = scanner.nextInt();
        }

        int weight = 0;
        while (weight < 30 || weight > 300) {
            System.out.println("Write your weight in kg (30-300): ");
            weight = scanner.nextInt();
        }

        int height = 0;
        while (height < 100 || height > 230) {
            System.out.println("Write your height in cm (100-230): ");
            height = scanner.nextInt();
        }

        int weeklyGoal = 0;
        while (weeklyGoal < 30 || weeklyGoal > 1500) {
            System.out.println("Write weekly goal in minutes (30-1500): ");
            weeklyGoal = scanner.nextInt();
        }

        // 2. Data storage
        int[] minutesByDay = new int[7];
        double[] caloriesByDay = new double[7];
        ArrayList<String> history = new ArrayList<>();
        HashMap<String, Integer> activityMap = new HashMap<>();

        activityMap.put("Walking", 0);
        activityMap.put("Running", 0);
        activityMap.put("Cycling", 0);
        activityMap.put("Strength", 0);

        // Challenge variables
        boolean hasChallenge = false;
        String chalActivity = "";
        int chalTarget = 0;
        int chalStartMins = 0;

        // 3. Main menu loop
        while (true) {
            System.out.println("\n=== FITNESS TRACKER (" + name + ") ===");
            System.out.println("1. Add workout");
            System.out.println("2. Workout history");
            System.out.println("3. Weekly statistics");
            System.out.println("4. Minutes by activity");
            System.out.println("5. Check and update goal");
            System.out.println("6. Random challenge");
            System.out.println("0. Exit");
            System.out.println("Write command: ");

            int command = scanner.nextInt();

            if (command == 0) {
                System.out.println("Exit program. Goodbye!");
                break;
            }

            switch (command) {
                case 1:
                    int day = 0;
                    while (day < 1 || day > 7) {
                        System.out.println("Write day of week (1-Mon ... 7-Sun): ");
                        day = scanner.nextInt();
                    }

                    int actCode = 0;
                    while (actCode < 1 || actCode > 4) {
                        System.out.println("Activity: 1-Walking, 2-Running, 3-Cycling, 4-Strength");
                        System.out.println("Write activity code (1-4): ");
                        actCode = scanner.nextInt();
                    }

                    String actName = "";
                    double met = 0;
                    if (actCode == 1) { actName = "Walking"; met = 3.5; }
                    if (actCode == 2) { actName = "Running"; met = 8.0; }
                    if (actCode == 3) { actName = "Cycling"; met = 6.0; }
                    if (actCode == 4) { actName = "Strength"; met = 5.0; }

                    System.out.println("Write duration in minutes (1-240): ");
                    int mins = scanner.nextInt();
                    if (mins < 1 || mins > 240) {
                        System.out.println("Error: duration must be 1-240 min.");
                        break;
                    }

                    int dayIndex = day - 1;
                    if (minutesByDay[dayIndex] + mins > 600) {
                        System.out.println("Error: daily limit 600 min exceeded.");
                        break;
                    }

                    // Formula from task: MET * weight * mins / 60.0
                    double burned = met * weight * mins / 60.0;
                    double burnedRounded = Math.round(burned * 10.0) / 10.0;

                    // Update all 4 structures
                    minutesByDay[dayIndex] = minutesByDay[dayIndex] + mins;
                    caloriesByDay[dayIndex] = caloriesByDay[dayIndex] + burned;
                    activityMap.put(actName, activityMap.get(actName) + mins);

                    String record = "Day " + day + " | " + actName + " | " + mins + " min | " + burnedRounded + " kcal";
                    history.add(record);

                    System.out.println("Workout saved!");

                    // Check active challenge
                    if (hasChallenge && actName.equals(chalActivity)) {
                        int progress = activityMap.get(chalActivity) - chalStartMins;
                        if (progress >= chalTarget) {
                            System.out.println("Challenge completed!");
                            hasChallenge = false;
                        } else {
                            System.out.println("Challenge progress: " + progress + "/" + chalTarget + " min");
                        }
                    }
                    break;

                case 2:
                    if (history.isEmpty()) {
                        System.out.println("History is empty.");
                    } else {
                        System.out.println("--- Workout History ---");
                        for (String item : history) {
                            System.out.println(item);
                        }
                    }
                    break;

                case 3:
                    int totalMins = 0;
                    double totalCals = 0;
                    int maxMins = 0;
                    int bestDay = 0;

                    System.out.println("--- Weekly Statistics ---");
                    for (int i = 0; i < 7; i++) {
                        double dayCals = Math.round(caloriesByDay[i] * 10.0) / 10.0;
                        System.out.println("Day " + (i + 1) + ": " + minutesByDay[i] + " min | " + dayCals + " kcal");
                        totalMins = totalMins + minutesByDay[i];
                        totalCals = totalCals + caloriesByDay[i];

                        if (minutesByDay[i] > maxMins) {
                            maxMins = minutesByDay[i];
                            bestDay = i + 1;
                        }
                    }

                    double avgMins = Math.round((totalMins / 7.0) * 10.0) / 10.0;
                    double goalPercent = Math.round((totalMins * 100.0 / weeklyGoal) * 10.0) / 10.0;
                    double totalCalsRounded = Math.round(totalCals * 10.0) / 10.0;

                    System.out.println("Total: " + totalMins + " min (" + totalCalsRounded + " kcal)");
                    System.out.println("Daily average: " + avgMins + " min");
                    System.out.println("Goal progress: " + goalPercent + "%");

                    if (totalMins == 0) {
                        System.out.println("Most active day: no data");
                    } else {
                        System.out.println("Most active day: Day " + bestDay + " (" + maxMins + " min)");
                    }

                    if (goalPercent < 50.0) {
                        System.out.println("Status: Low activity");
                    } else if (goalPercent < 100.0) {
                        System.out.println("Status: In progress");
                    } else {
                        System.out.println("Status: Goal completed");
                    }
                    break;

                case 4:
                    System.out.println("--- Minutes by Activity ---");
                    System.out.println("Walking: " + activityMap.get("Walking") + " min");
                    System.out.println("Running: " + activityMap.get("Running") + " min");
                    System.out.println("Cycling: " + activityMap.get("Cycling") + " min");
                    System.out.println("Strength: " + activityMap.get("Strength") + " min");
                    break;

                case 5:
                    System.out.println("Current goal: " + weeklyGoal + " min.");
                    int newGoal = 0;
                    while (newGoal < 30 || newGoal > 1500) {
                        System.out.println("Write new goal (30-1500 min): ");
                        newGoal = scanner.nextInt();
                    }
                    weeklyGoal = newGoal;
                    System.out.println("Goal updated!");
                    break;

                case 6:
                    if (hasChallenge) {
                        int done = activityMap.get(chalActivity) - chalStartMins;
                        System.out.println("Active challenge: " + chalActivity + " (" + done + "/" + chalTarget + " min)");
                        break;
                    }

                    int actRnd = random.nextInt(4);
                    String offeredAct = "";
                    if (actRnd == 0) offeredAct = "Walking";
                    if (actRnd == 1) offeredAct = "Running";
                    if (actRnd == 2) offeredAct = "Cycling";
                    if (actRnd == 3) offeredAct = "Strength";

                    // Random minutes: 10, 15, 20, 25 or 30
                    int offeredMins = (random.nextInt(5) + 2) * 5;

                    int choice;
                    do {
                        System.out.println("New challenge: " + offeredAct + " for " + offeredMins + " min");
                        System.out.println("Accept? (1 - Yes, 2 - No): ");
                        choice = scanner.nextInt();
                    } while (choice != 1 && choice != 2);

                    if (choice == 1) {
                        hasChallenge = true;
                        chalActivity = offeredAct;
                        chalTarget = offeredMins;
                        chalStartMins = activityMap.get(offeredAct);
                        System.out.println("Challenge accepted!");
                    } else {
                        System.out.println("Challenge declined.");
                    }
                    break;

                default:
                    System.out.println("Unknown command.");
            }
        }
        scanner.close();
    }
}
