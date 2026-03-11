import java.io.*;
import java.util.Scanner;

public class ReadEnv {
	public static String getEnvVar(String fileName, String envVar) {
		File file = new File(fileName);
		try (Scanner scan = new Scanner(file)) {
			while (scan.hasNext()) {
				String[] str = scan.nextLine().split("=", 2);
				String key = str[0].trim();
				String value = str[1].trim();
				if (key.equals(envVar)) {
					return value;
				}
			}
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}
		return "Well something clearly went wrong if you are down here";
	}
}