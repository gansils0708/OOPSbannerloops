public class OOPSbannerloops {
    public static void main(String[] args) {

        // Define a String array for banner lines
        String[] lines = new String[7];

        // Populate each index with banner text using String.join()
        lines[0] = String.join(" ", " *** ", " ***** ");
        lines[1] = String.join(" ", "**   **", "**     ");
        lines[2] = String.join(" ", "**   **", "**     ");
        lines[3] = String.join(" ", "**   **", " ***** ");
        lines[4] = String.join(" ", "**   **", "     **");
        lines[5] = String.join(" ", "**   **", "**   **");
        lines[6] = String.join(" ", " *** ", " ***** ");

        // Use a for-each loop to print each line
        for (String line : lines) {
            System.out.println(line);
        }
    }
}