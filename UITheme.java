import javax.swing.*;
import java.awt.*;

public class UITheme {
    public static Color bg = new Color(20,20,20);
    public static Color card = new Color(35,35,35);
    public static Color primary = new Color(100,149,237);

    public static JPanel card(int w,int h){
        JPanel p = new JPanel();
        p.setPreferredSize(new Dimension(w,h));
        p.setBackground(card);
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        return p;
    }

    public static JButton button(String text){
        JButton b = new JButton(text);
        b.setBackground(primary);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        return b;
    }
}