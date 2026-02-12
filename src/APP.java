import com.ccl.ui.LoginJFrame;

public class APP {
    public static void main(String[] args) {
        //程序入口
        LoginJFrame.addUser("ccl", "123");
        LoginJFrame.getUsers();

        new LoginJFrame();
    }
}
