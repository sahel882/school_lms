package lk.school.ecole.taskicon;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TaskIcon {

    private static Image appIcon;

    static {
        try {
            URL iconPath = TaskIcon.class.getResource("/lk/school/ecole/img/ecole.png");
            ImageIcon icon = new ImageIcon(iconPath);
            TaskIcon.appIcon = icon.getImage();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Invalid icon path...");
        }
    }

    public static void applyIcon(JFrame frame) {
        if (frame != null) {
            frame.setIconImage(appIcon);
        }
    }
}