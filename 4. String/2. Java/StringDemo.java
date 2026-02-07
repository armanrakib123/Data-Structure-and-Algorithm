public class StringDemo {
    public static void main(String[] args) {
        String text = "  Learning Java is Fun!  ";

        // 1. Trimming whitespace and changing case
        String cleanText = text.trim().toLowerCase(); 
        System.out.println("Cleaned: " + cleanText); // "learning java is fun!"

        // 2. Checking for content
        if (cleanText.contains("java")) {
            System.out.println("Found Java!");
        }

        // 3. Replacing parts
        String rewritten = cleanText.replace("fun", "awesome");
        System.out.println("Rewritten: " + rewritten);

        // 4. Slicing with Substring
        String firstWord = cleanText.substring(0, 8);
        System.out.println("First word: " + firstWord);
    }
}