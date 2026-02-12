package com.ccl.ui;

import com.ccl.data.User;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

//登陆有关逻辑
public class LoginJFrame extends JFrame implements MouseListener {
    //数据库
    private static ArrayList<User> users = new ArrayList<>();
    //按钮
    JButton loginJButton = new JButton(new ImageIcon("image/login/登录按钮.png"));
    JButton registerJButton = new JButton(new ImageIcon("image/login/注册按钮.png"));
    //创建明文输入框对象
    JTextField usernameText = new JTextField();
    //创建密文输入框对象
    JPasswordField passwordText = new JPasswordField();
    //创建明文输入框对象
    JTextField codeText = new JTextField();
    //创建验证码文本
    String codeStr = "";
    JLabel rightCodeText = new JLabel();

    public LoginJFrame() {
        initJFrame();

        initCode();

        initView();

        this.setVisible(true);
    }

    public static void addUser(String name, String password) {
        users.add(new User(name, password));
    }

    public static void getUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }

    private void initCode() {
        codeStr = createCode(5);
        rightCodeText.setText(codeStr);
    }

    private void initView() {
        //用户名
        //“用户名”标题
        JLabel usernameImage = new JLabel(new ImageIcon("image/login/用户名.png"));
        usernameImage.setBounds(116, 135, 47, 17);

        usernameText.setBounds(195, 134, 200, 30);

        this.getContentPane().add(usernameImage);
        this.getContentPane().add(usernameText);

        //密码
        //“密码”标题
        JLabel passwordImage = new JLabel(new ImageIcon("image/login/密码.png"));
        passwordImage.setBounds(130, 195, 32, 16);

        passwordText.setBounds(195, 195, 200, 30);

        this.getContentPane().add(passwordImage);
        this.getContentPane().add(passwordText);

        //验证码
        //“验证码”标题
        JLabel codeImage = new JLabel(new ImageIcon("image/login/验证码.png"));
        codeImage.setBounds(133, 256, 50, 30);

        codeText.setBounds(195, 256, 100, 30);

        rightCodeText.setBounds(300, 256, 50, 30);
        rightCodeText.addMouseListener(this);

        this.getContentPane().add(codeImage);
        this.getContentPane().add(codeText);
        this.getContentPane().add(rightCodeText);

        //按钮（“登陆”，“注册”）
        loginJButton.setBounds(123, 310, 128, 47);
        //去除按钮的默认边框
        loginJButton.setBorderPainted(false);
        //去除按钮的默认背景
        loginJButton.setContentAreaFilled(false);
        registerJButton.setBounds(256, 310, 128, 47);
        //去除按钮的默认边框
        registerJButton.setBorderPainted(false);
        //去除按钮的默认背景
        registerJButton.setContentAreaFilled(false);
        //按钮绑定监听事件
        loginJButton.addMouseListener(this);
        registerJButton.addMouseListener(this);

        this.getContentPane().add(loginJButton);
        this.getContentPane().add(registerJButton);

        //设置背景
        JLabel background = new JLabel(new ImageIcon("image/register/background.png"));
        background.setBounds(0, 0, 470, 390);

        this.getContentPane().add(background);
    }

    private void initJFrame() {
        //设置界面宽高
        this.setSize(488, 430);
        //设置界面标题
        this.setTitle("拼图 登陆");
        //设置页面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //取消默认居中
        this.setLayout(null);
    }

    private void login() {
        if (codeText.getText().equals("") || usernameText.getText().equals("") || passwordText.getText().equals("")) {
            return;
        }
        if (checkCode()) {
            if (checkPassword()) {
                //关闭此界面
                this.setVisible(false);
                //进入游戏
                new GameJFrame();
            } else {
                //弹出错误提示对话框
                JDialog jDialog = new JDialog();
                jDialog.setBounds(0, 0, 300, 130);
                jDialog.setAlwaysOnTop(true);
                jDialog.setModal(true);
                jDialog.setLocationRelativeTo(null);
                jDialog.setLayout(null);

                JLabel jLabel = new JLabel("用户名或密码错误！");
                jLabel.setBounds(90, 30, 120, 30);

                jDialog.getContentPane().add(jLabel);
                jDialog.setVisible(true);

                //更换验证码
                initCode();
            }
        } else {
            //弹出错误提示对话框
            JDialog jDialog = new JDialog();
            jDialog.setBounds(0, 0, 300, 130);
            jDialog.setAlwaysOnTop(true);
            jDialog.setModal(true);
            jDialog.setLocationRelativeTo(null);
            jDialog.setLayout(null);

            JLabel jLabel = new JLabel("验证码错误！");
            jLabel.setBounds(90, 30, 120, 30);

            jDialog.getContentPane().add(jLabel);
            jDialog.setVisible(true);
            //更换验证码
            initCode();
        }
    }

    private boolean checkPassword() {
        String name = usernameText.getText();
        String password = passwordText.getText();

        if (!users.isEmpty()) {
            for (User user : users) {
                if (user.getName().equals(name) && user.getPassword().equals(password)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkCode() {
        return codeText.getText().equals(codeStr);
    }

    private void regist() {
        //打印一下此时所有的用户
        getUsers();
        //关闭此界面
        this.setVisible(false);
        //进入注册界面
        new RegisterJFrame();
    }

    private String createCode(int number) {
        String code = "";
        for (int i = 0; i < number; i++) {
            //65-90,97-122,48-57
            if ((int) (Math.random() * 2) == 0) {
                //随机大小写字母
                code += (char) ((int) (Math.random() * 26) + 65 + ((int) (Math.random() * 2)) * 32);
            } else {
                //随机数字
                code += (char) ((int) (Math.random() * 10) + 48);
            }
        }
        return code;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == loginJButton) {
            loginJButton.setIcon(new ImageIcon("image/login/登录按下.png"));
            System.out.println("登录按下");
        } else if (obj == registerJButton) {
            registerJButton.setIcon(new ImageIcon("image/login/注册按下.png"));
            System.out.println("注册按下");
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == loginJButton) {
            loginJButton.setIcon(new ImageIcon("image/login/登录按钮.png"));
            //登录逻辑
            login();
            System.out.println("登录松开");
        } else if (obj == registerJButton) {
            registerJButton.setIcon(new ImageIcon("image/login/注册按钮.png"));
            //注册逻辑
            regist();
            System.out.println("注册松开");
        } else if (obj == rightCodeText) {
            //更换验证码
            initCode();
            System.out.println("重置验证码");
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
