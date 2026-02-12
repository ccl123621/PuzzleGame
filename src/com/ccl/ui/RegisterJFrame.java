package com.ccl.ui;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class RegisterJFrame extends JFrame implements MouseListener {
    //菜单
    JMenuItem backItem = new JMenuItem("返回");
    JMenuItem exitItem = new JMenuItem("退出");
    //按钮
    JButton registerButton = new JButton(new ImageIcon("image/register/注册按钮.png"));
    JButton re_enterButton = new JButton(new ImageIcon("image/register/重置按钮.png"));
    //文本
    JTextField usernameText = new JTextField();
    JPasswordField passwordText = new JPasswordField();
    JPasswordField passwordConfirmText = new JPasswordField();

    //注册有关逻辑
    public RegisterJFrame() {
        initFrame();

        initJMenuBar();

        initView();

        this.setVisible(true);
    }

    private void initJMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();
        JMenu function = new JMenu("功能");

        backItem.addMouseListener(this);
        exitItem.addMouseListener(this);

        function.add(backItem);
        function.add(exitItem);
        jMenuBar.add(function);
        this.setJMenuBar(jMenuBar);
    }

    private void initView() {
        //注册用户名
        JLabel usernameImage = new JLabel(new ImageIcon("image/register/注册用户名.png"));
        usernameImage.setBounds(110, 135, 79, 17);
        this.getContentPane().add(usernameImage);

        usernameText.setBounds(195, 134, 150, 30);
        this.getContentPane().add(usernameText);

        //注册密码
        JLabel passwordImage = new JLabel(new ImageIcon("image/register/注册密码.png"));
        passwordImage.setBounds(120, 195, 79, 16);
        this.getContentPane().add(passwordImage);

        passwordText.setBounds(195, 195, 200, 30);
        this.getContentPane().add(passwordText);

        //确认注册密码
        JLabel passwordConfirmImage = new JLabel(new ImageIcon("image/register/再次输入密码.png"));
        passwordConfirmImage.setBounds(95, 256, 100, 30);
        this.getContentPane().add(passwordConfirmImage);

        passwordConfirmText.setBounds(195, 256, 200, 30);
        this.getContentPane().add(passwordConfirmText);

        //按钮
        registerButton.setBounds(123, 310, 128, 47);
        //去除按钮的默认边框
        registerButton.setBorderPainted(false);
        //去除按钮的默认背景
        registerButton.setContentAreaFilled(false);
        this.getContentPane().add(registerButton);

        re_enterButton.setBounds(256, 310, 128, 47);
        //去除按钮的默认边框
        re_enterButton.setBorderPainted(false);
        //去除按钮的默认背景
        re_enterButton.setContentAreaFilled(false);
        this.getContentPane().add(re_enterButton);

        //按钮绑定监听事件
        registerButton.addMouseListener(this);
        re_enterButton.addMouseListener(this);

        //背景
        JLabel background = new JLabel(new ImageIcon("image/register/background.png"));
        background.setBounds(0, 0, 470, 440);
        this.getContentPane().add(background);
    }

    private void initFrame() {
        //设置界面宽高
        this.setSize(488, 500);
        //设置界面标题
        this.setTitle("拼图 注册");
        //设置页面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //取消默认居中
        this.setLayout(null);
    }

    private void registUser() {
        String username = usernameText.getText();
        String password = passwordText.getText();
        String passwordConfirm = passwordConfirmText.getText();

        //未输入时不做处理
        if (username.equals("") || password.equals("") || passwordConfirm.equals("")) {
            return;
        }
        //两次密码一致
        if (password.equals(passwordConfirm)) {
            //添加用户
            LoginJFrame.addUser(username, password);
            //清空输入
            usernameText.setText("");
            passwordText.setText("");
            passwordConfirmText.setText("");
            //弹出成功提示
            JDialog jDialog = new JDialog();
            jDialog.setBounds(0, 0, 300, 130);
            jDialog.setAlwaysOnTop(true);
            jDialog.setModal(true);
            jDialog.setLocationRelativeTo(null);
            jDialog.setLayout(null);

            JLabel jLabel = new JLabel("注册成功！");
            jLabel.setBounds(90, 30, 120, 30);

            jDialog.getContentPane().add(jLabel);
            jDialog.setVisible(true);

            //返回登录界面
            this.setVisible(false);
            new LoginJFrame();
        } else {
            //弹出密码不一致报错
            JDialog jDialog = new JDialog();
            jDialog.setBounds(0, 0, 300, 130);
            jDialog.setAlwaysOnTop(true);
            jDialog.setModal(true);
            jDialog.setLocationRelativeTo(null);
            jDialog.setLayout(null);

            JLabel jLabel = new JLabel("密码不一致！");
            jLabel.setBounds(90, 30, 120, 30);

            jDialog.getContentPane().add(jLabel);
            jDialog.setVisible(true);
        }
    }

    private void re_enter() {
        usernameText.setText("");
        passwordText.setText("");
        passwordConfirmText.setText("");
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == registerButton) {
            registerButton.setIcon(new ImageIcon("image/register/注册按下.png"));
            System.out.println("注册按下");
        } else if (obj == re_enterButton) {
            re_enterButton.setIcon(new ImageIcon("image/register/重置按下.png"));
            System.out.println("重置按下");
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == registerButton) {
            registerButton.setIcon(new ImageIcon("image/register/注册按钮.png"));
            //注册逻辑
            registUser();
            System.out.println("注册松开");
        } else if (obj == re_enterButton) {
            re_enterButton.setIcon(new ImageIcon("image/register/重置按钮.png"));
            //重置输入
            re_enter();
            System.out.println("重置松开");
        } else if (obj == backItem) {
            this.setVisible(false);
            new LoginJFrame();
            System.out.println("返回按下");
        } else if (obj == exitItem) {
            System.exit(0);
        }

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
