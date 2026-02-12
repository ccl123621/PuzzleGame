package com.ccl.test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test2 {
    public static void main(String[] args) {
        JFrame jFrame = new JFrame();
        //设置界面宽高
        jFrame.setSize(603, 680);
        //设置界面标题
        jFrame.setTitle("事件演示");
        //设置页面置顶
        jFrame.setAlwaysOnTop(true);
        //设置界面居中
        jFrame.setLocationRelativeTo(null);
        //设置关闭模式
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //取消默认的居中放置，以正常加载组件位置
        jFrame.setLayout(null);

        //创建按钮对象
        JButton jtb = new JButton("点我");
        jtb.setBounds(0, 0, 100, 50);
        //添加监听，由于该类实例仅用于jtb的逻辑，使用匿名内部类
        jtb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("按钮被点击了");
            }
        });
        //添加按钮到界面中
        jFrame.getContentPane().add(jtb);


        jFrame.setVisible(true);
    }
}
