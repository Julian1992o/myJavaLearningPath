
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("File:");
        String file = scan.nextLine();
        System.out.println("Team:");
        String team = scan.nextLine();
        int games = 0;
        int win = 0;
        int loss = 0;
        try (Scanner fileReader = new Scanner(Paths.get(file))) {
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(",");

                String homeTeam = parts[0];
                String visitingTeam = parts[1];
                int scoreHomeTeam = Integer.valueOf(parts[2]);
                int scoreVisitingTeam = Integer.valueOf(parts[3]);
                if (line.contains(team)) {
                    games++;
                    if (team.equals(homeTeam) && scoreHomeTeam > scoreVisitingTeam) {
                        win++;
                    } else if (team.equals(visitingTeam) && scoreHomeTeam < scoreVisitingTeam) {
                        win++;

                    } else {
                        loss++;
                    }
                }

            }
        }

        catch (Exception e) {
            System.out.println("Reading the file failed.");
        }
        System.out.println("Games: " + games);
        System.out.println("Wins: " + win);
        System.out.println("Losses: " + loss);
    }

}
