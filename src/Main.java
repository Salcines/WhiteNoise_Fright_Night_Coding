import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main (String[] args) {
        String dataset = "Dataset/dataset.txt";

        try {
            String degrees = readFile(dataset);
            long total = 0L;

            for (String degree : degrees.split(",")) {
                degree = degree.trim();
                if (!degree.isEmpty()) {
                    total+= Long.parseLong(degree);
                }
            }

            int orientation = (int) ((total % 360) + 360) % 360;

            System.out.println("orientation degrees: " + orientation);

        } catch (IOException ex) {
            System.out.println("Error reading file: " + ex.getMessage());
        }
    }

    private static String readFile(String dataset) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(dataset))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
        }
        return sb.toString();
    }
}
