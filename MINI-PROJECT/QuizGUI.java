import javax.swing.*;
import java.awt.*;

public class QuizGUI extends JFrame {

    Question[] q;
    int i=0,score=0;
    String user;

    JLabel ques;
    JRadioButton[] opt=new JRadioButton[4];
    ButtonGroup g;

    public QuizGUI(String user, Quiz quiz){

        this.user=user;
        this.q = quiz.questions.toArray(new Question[0]);

        setSize(500,300);
        setLayout(new GridLayout(6,1));

        ques = new JLabel();
        add(ques);

        g = new ButtonGroup();
        for(int j=0;j<4;j++){
            opt[j]=new JRadioButton();
            g.add(opt[j]);
            add(opt[j]);
        }

        JButton next = new JButton("Next");
        add(next);

        next.addActionListener(e -> {
            for(int j=0;j<4;j++){
                if(opt[j].isSelected() && j+1==q[i].correct)
                    score++;
            }
            i++;
            load();
        });

        load();
        setVisible(true);
    }

    void load(){
        if(i<q.length){
            ques.setText(q[i].q);
            for(int j=0;j<4;j++) opt[j].setText(q[i].opt[j]);
            g.clearSelection();
        } else {
            int percent = score*100/q.length;
            DataStore.results.put(user, percent);
            JOptionPane.showMessageDialog(this, user+" Score: "+percent+"%");
            dispose();
        }
    }
}