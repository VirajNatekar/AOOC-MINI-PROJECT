import javax.swing.*;
import java.awt.*;

public class OrganizerPage extends JFrame {

    HomePage home; // reference

    public OrganizerPage(HomePage home){

        this.home = home; // ✅ store reference

        setTitle("Organizer");
        setSize(400,300);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.bg);
        setLayout(new GridBagLayout());

        JPanel card = UITheme.card(250,200);

        JLabel title = new JLabel("Organizer Panel");
        title.setForeground(Color.WHITE);

        JButton create = UITheme.button("Create Quiz");
        JButton back = UITheme.button("Back");

        create.addActionListener(e -> new CreateQuizPage());

        // ✅ BACK BUTTON WORKING
        back.addActionListener(e -> {

            if(home != null){
                home.loadQuizzes();   // refresh quiz list
                home.setVisible(true); // show home again
            }

            dispose(); // close organizer
        });

        card.add(title);
        card.add(Box.createVerticalStrut(20));
        card.add(create);
        card.add(Box.createVerticalStrut(10));
        card.add(back);

        add(card);
        setVisible(true);
    }
}