import java.io.*;
import java.util.*;


public class Leaderboard {

	private final String FILE_NAME = "Leaderboard.txt";
	private List<Score> scores = new ArrayList<>();
	
	
	public Leaderboard() {
		loadScores();
	}
	
	public void addScore(Score score) {
		scores.add(score);
		sortScores();
		saveScores();
	}
	
	public List<Score> getTopScores(int limit) {
		return scores.subList(0, Math.min(limit, scores.size()));
	}
	
	private void sortScores() {
		scores.sort((a,b) -> b.getValue()- a.getValue());
	}
	
	private void loadScores() {
		try {
			File file = new File (FILE_NAME);
			if (!file.exists())
				return;
			
			Scanner scan = new Scanner(file);
			while (scan.hasNextLine()) {
				String line = scan.nextLine();
				String[] part = line.split(",");
				String name = part[0];
				int value = Integer.parseInt(part[1]);
				scores.add(new Score(name, value));
				
			}
			scan.close();
			sortScores();
		} catch (Exception e) {
			System.out.println("Error loading leaderboard.");
		}
	}
	
	private void saveScores() {
		try (FileWriter writer = new FileWriter(FILE_NAME)) {
			for (Score score : scores) {
				writer.write(score.toString() + "\n");
				
			}
			writer.close();
			
		} catch (Exception e) {
			System.out.println("Error saving leaderboard.");
			
		}
	}
	
}
