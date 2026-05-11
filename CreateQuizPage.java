import javax.swing.*;
import java.awt.*;

public class CreateQuizPage extends JFrame {

    JTextField titleField, questionField, correctField;
    JTextField[] optionFields = new JTextField[4];

    JButton addBtn, publishBtn;

    Quiz quiz = null;

    public CreateQuizPage() {

        setTitle("Create Quiz");
        setSize(500,600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.bg);
        setLayout(new GridBagLayout());

        JPanel card = UITheme.card(350,500);

        JLabel heading = new JLabel("Create Quiz");
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        titleField = new JTextField();
        titleField.setBorder(BorderFactory.createTitledBorder("Quiz Title"));

        questionField = new JTextField();
        questionField.setBorder(BorderFactory.createTitledBorder("Question"));

        for(int i=0;i<4;i++){
            optionFields[i] = new JTextField();
            optionFields[i].setBorder(
                BorderFactory.createTitledBorder("Option " + (i+1))
            );
        }

        correctField = new JTextField();
        correctField.setBorder(
            BorderFactory.createTitledBorder("Correct Option (1-4)")
        );

        addBtn = UITheme.button("Add Question");
        publishBtn = UITheme.button("Publish Quiz");

        // ================= ADD QUESTION =================
        addBtn.addActionListener(e -> {

            String title = titleField.getText().trim();
            String question = questionField.getText().trim();
            String correctText = correctField.getText().trim();

            // ❌ EMPTY FIELD CHECK
            if(title.isEmpty()){
                JOptionPane.showMessageDialog(this, "Enter Quiz Title");
                return;
            }

            if(question.isEmpty()){
                JOptionPane.showMessageDialog(this, "Enter Question");
                return;
            }

            if(correctText.isEmpty()){
                JOptionPane.showMessageDialog(this, "Enter Correct Option");
                return;
            }

            // ❌ OPTIONS EMPTY CHECK
            String[] opts = new String[4];
            for(int i=0;i<4;i++){
                opts[i] = optionFields[i].getText().trim();
                if(opts[i].isEmpty()){
                    JOptionPane.showMessageDialog(this, "All options are required");
                    return;
                }
            }

            // ❌ INVALID CORRECT OPTION CHECK
            int correct;
            try {
                correct = Integer.parseInt(correctText);
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Correct option must be a number (1-4)");
                return;
            }

            if(correct < 1 || correct > 4){
                JOptionPane.showMessageDialog(this, "Correct option must be between 1 and 4");
                return;
            }

            // ❌ NULL QUIZ FIX
            if(quiz == null){
                quiz = new Quiz(title);
                titleField.setEditable(false); // lock title after first question
            }

            // ✅ ADD QUESTION
            quiz.add(new Question(question, opts, correct));

            JOptionPane.showMessageDialog(this, "Question Added Successfully!");

            // 🔄 CLEAR INPUT FIELDS
            questionField.setText("");
            correctField.setText("");
            for(JTextField f : optionFields){
                f.setText("");
            }
        });

        // ================= PUBLISH QUIZ =================
        publishBtn.addActionListener(e -> {

            // ❌ NULL QUIZ CHECK
            if(quiz == null){
                JOptionPane.showMessageDialog(this, "No quiz created yet");
                return;
            }

            // ❌ NO QUESTIONS CHECK
            if(quiz.questions.size() == 0){
                JOptionPane.showMessageDialog(this, "Add at least one question");
                return;
            }

            DataStore.quizzes.add(quiz);

            JOptionPane.showMessageDialog(this, "Quiz Published Successfully!");

            dispose();
        });

        // ================= UI =================
        card.add(heading);
        card.add(Box.createVerticalStrut(10));
        card.add(titleField);
        card.add(questionField);

        for(JTextField f : optionFields){
            card.add(f);
        }

        card.add(correctField);
        card.add(Box.createVerticalStrut(10));
        card.add(addBtn);
        card.add(publishBtn);

        add(card);
        setVisible(true);
    }
}