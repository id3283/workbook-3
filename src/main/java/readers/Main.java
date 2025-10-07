package readers;

public class Main {
    public static void main(String[] args) {
        JankyBufferedReader jbr = null;
        if(true) {
            JankyFileReader jfr = new JankyFileReader();
            jbr = new JankyBufferedReader(jfr);
        }

        System.out.println(jbr);

    }
}
