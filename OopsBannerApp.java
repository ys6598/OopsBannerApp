public class OopsBannerApp {

    // Helper method: returns a single banner line for character 'O'
    static String buildO(int row) {
        String[] oPattern = {
            "  *****  ",
            " *     * ",
            "*       *",
            "*       *",
            "*       *",
            " *     * ",
            "  *****  "
        };
        return oPattern[row];
    }

    // Helper method: returns a single banner line for character 'P'
    static String buildP(int row) {
        String[] pPattern = {
            "  *****  ",
            " *     * ",
            "*       *",
            "*       *",
            "*        ",
            " *       ",
            "  *****  "
        };
        return pPattern[row];
    }

    // Helper method: returns a single banner line for character 'S'
    static String buildS(int row) {
        String[] sPattern = {
            "*******  ",
            "*      * ",
            "*      * ",
            "*******  ",
            "*        ",
            "*        ",
            "*        "
        };
        return sPattern[row];
    }

    public static void main(String[] args) {
        // Declare and initialize banner by invoking helper methods per row
        String[] banner = {
            String.join(" ", buildO(0), buildP(0), buildS(0)),
            String.join(" ", buildO(1), buildP(1), buildS(1)),
            String.join(" ", buildO(2), buildP(2), buildS(2)),
            String.join(" ", buildO(3), buildP(3), buildS(3)),
            String.join(" ", buildO(4), buildP(4), buildS(4)),
            String.join(" ", buildO(5), buildP(5), buildS(5)),
            String.join(" ", buildO(6), buildP(6), buildS(6))
        };
        // Use enhanced for loop to print each line
        for (String line : banner) {
            System.out.println(line);
        }
    }
}