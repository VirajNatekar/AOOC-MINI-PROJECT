import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    JTextField nameField;
    JComboBox<String> quizList;

    public HomePage() {

        setTitle("Online Quiz Management System");
        setSize(700,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(UITheme.bg);
        setLayout(new GridBagLayout());

        // MAIN WRAPPER (2 COLUMNS)
        JPanel wrapper = new JPanel(new GridLayout(1,2,30,0));
        wrapper.setOpaque(false);

        // ================= USER PANEL =================
        JPanel userCard = UITheme.card(300,300);

        JLabel userTitle = new JLabel("User Panel");
        userTitle.setForeground(Color.WHITE);
        userTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField();
        nameField.setBorder(BorderFactory.createTitledBorder("Enter Your Name"));

        quizList = new JComboBox<>();
        loadQuizzes(); // load data

        JButton startBtn = UITheme.button("Start Quiz");

        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        startBtn.addActionListener(e -> {

            String user = nameField.getText().trim();
            int index = quizList.getSelectedIndex();

            // ❌ validation
            if(user.isEmpty()){
                JOptionPane.showMessageDialog(this, "Please enter your name");
                return;
            }

            if(index < 0){
                JOptionPane.showMessageDialog(this, "No quiz available");
                return;
            }

            // ✅ open quiz
            new QuizGUI(user, DataStore.quizzes.get(index));
            dispose();
        });

        userCard.add(userTitle);
        userCard.add(Box.createVerticalStrut(10));
        userCard.add(nameField);
        userCard.add(Box.createVerticalStrut(10));
        userCard.add(quizList);
        userCard.add(Box.createVerticalStrut(20));
        userCard.add(startBtn);

        // ================= ORGANIZER PANEL =================
        JPanel orgCard = UITheme.card(300,300);

        JLabel orgTitle = new JLabel("Organizer Panel");
        orgTitle.setForeground(Color.WHITE);
        orgTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel desc = new JLabel("<html><center>Create and manage quizzes</center></html>");
        desc.setForeground(Color.LIGHT_GRAY);
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton orgBtn = UITheme.button("Go to Organizer");
        orgBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        orgBtn.addActionListener(e -> {
            new OrganizerPage(this); // pass reference
            setVisible(false);       // hide home
        });

        orgCard.add(orgTitle);
        orgCard.add(Box.createVerticalStrut(20));
        orgCard.add(desc);
        orgCard.add(Box.createVerticalStrut(40));
        orgCard.add(orgBtn);

        // ADD BOTH PANELS
        wrapper.add(userCard);
        wrapper.add(orgCard);

        add(wrapper);
        setVisible(true);
    }

    // 🔄 REFRESH QUIZ LIST
    public void loadQuizzes(){
        quizList.removeAllItems();

        for(Quiz q : DataStore.quizzes){
            if(q != null && q.title != null){
                quizList.addItem(q.title);
            }
        }
    }
}