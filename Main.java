public class Main {
    public static void main(String[] args) {

        // Default quiz (avoid empty UI)
        Quiz q = new Quiz("Sample Quiz");
        q.add(new Question("2+2?", new String[]{"1","2","3","4"},4));
        DataStore.quizzes.add(q);

        new HomePage();
    }
}