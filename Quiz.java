import java.util.*;

public class Quiz {
    String title;
    ArrayList<Question> questions = new ArrayList<>();

    public Quiz(String t){
        title = t;
    }

    public void add(Question q){
        questions.add(q);
    }
}