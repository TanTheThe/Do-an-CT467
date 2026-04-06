
import ui.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author PC
 */
public class Main {

    public static void main(String[] args) {
        // Dùng giao diện hệ điều hành cho app trông tự nhiên hơn
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Không ảnh hưởng gì, dùng giao diện mặc định của Java
        }

        // Chạy UI trên Event Dispatch Thread — đúng chuẩn Swing
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
