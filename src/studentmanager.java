
import java.io.*;

public class studentmanager {

    private static final String FILE_NAME = "students.txt";

    // ADD
    public void addStudent(student s) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME, true));
            pw.println(s.toString());
            pw.close();
            System.out.println("Student added");
        } catch (Exception e) {
            System.out.println("Error");
        }
    }

    // DISPLAY ALL
    public void displayAllStudents() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (Exception e) {
            System.out.println("No data yet");
        }
    }

    // SEARCH
    public void searchStudent(String id) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(id)) {
                    System.out.println("FOUND: " + line);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Not found");
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}