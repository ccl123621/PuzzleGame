package com.ccl.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//游戏有关逻辑
public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    //正确数组
    final int[][] WIN = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0},};
    //拼图偏移
    final int X = 83;
    final int Y = 134;
    //图片路径
    String path = "image\\animal\\animal" + (int) (Math.random() * 8 + 1) + "\\";
    //图片位置数据
    int[][] data = new int[4][4];
    //记录空白方块在二维数组中的位置
    int x, y;
    //记录步数
    int step = 0;

    //创建选项下面的条目对象
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");
    JMenuItem accountItem = new JMenuItem("公众号");

    JMenuItem animalImageItem = new JMenuItem("动物");
    JMenuItem girlImageItem = new JMenuItem("美女");

    public GameJFrame() {
        //初始化界面
        initJFrame();

        //初始化菜单
        initJMenuBar();

        //初始化数据
        initData();

        //初始化图片
        initImage();

        //显示界面
        this.setVisible(true);
    }

    private void initData() {
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};

        //初始化步数
        step = 0;

        //打乱数组
        for (int i = 0; i < tempArr.length; i++) {
            int rand = (int) (Math.random() * 16);
            int temp = tempArr[i];
            tempArr[i] = tempArr[rand];
            tempArr[rand] = temp;
        }
        //四个一组赋值给二维数组。注：遍历思想很新
        for (int i = 0; i < tempArr.length; i++) {
            if (tempArr[i] == 0) {
                x = i / 4;
                y = i % 4;
            }
            data[i / 4][i % 4] = tempArr[i];
        }
    }

    private void initImage() {
        //细节：先加载的图片在上方，后加载的图片在下方
        this.getContentPane().removeAll();

        //显示步数
        JLabel stepCount = new JLabel("步数：" + step);
        stepCount.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepCount);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                //创建JLabel对象（管理容器）
                JLabel jLabel = new JLabel(new ImageIcon(path + data[i][j] + ".jpg"));
                //指定位置
                jLabel.setBounds(j * 105 + X, i * 105 + Y, 105, 105);
                //给图片添加边框
                jLabel.setBorder(new BevelBorder(BevelBorder.RAISED));
                //把管理容器添加到页面中
                this.getContentPane().add(jLabel);
            }
        }

        //添加背景图片
        ImageIcon bg = new ImageIcon("image\\background.png");
        JLabel background = new JLabel(bg);
        background.setBounds(40, 40, bg.getIconWidth(), bg.getIconHeight());
        this.getContentPane().add(background);

        //重新加载内容 注：页面无组件时添加组件会直接显示；页面已有组件时，若删除该组件，页面不会刷新，需要此函数重新加载页面
        this.getContentPane().repaint();
    }

    private void initJMenuBar() {
        //创建整个菜单对象
        JMenuBar jMenuBar = new JMenuBar();
        //创建菜单上面的三个选项的对象（功能 更换图像 关于我们）
        JMenu functionJMenu = new JMenu("功能");
        JMenu changeImageMenu = new JMenu("更换图像");
        JMenu aboutJMenu = new JMenu("关于我们");

        //将条目对象绑定事件监听
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);

        animalImageItem.addActionListener(this);
        girlImageItem.addActionListener(this);

        //将条目添加到选项下面
        changeImageMenu.add(animalImageItem);
        changeImageMenu.add(girlImageItem);

        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(closeItem);
        functionJMenu.add(changeImageMenu);

        aboutJMenu.add(accountItem);

        //将选项添加到菜单上面
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //给整个页面设置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        //设置界面宽高
        this.setSize(603, 680);
        //设置界面标题
        this.setTitle("拼图单机版 v1.0");
        //设置页面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //取消默认的居中放置，以正常加载组件位置
        this.setLayout(null);
        //给整个界面添加键盘监听事件
        this.addKeyListener(this);
    }

    private boolean isVictory() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (data[i][j] != WIN[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    private void victory() {
        //关闭键盘事件
        this.removeKeyListener(this);

        this.getContentPane().removeAll();

        JLabel stepCount = new JLabel("步数：" + step);
        stepCount.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepCount);

        //加载胜利图片
        JLabel jLabelWin = new JLabel(new ImageIcon("image/win.png"));
        jLabelWin.setBounds(203, 283, 197, 73);
        this.getContentPane().add(jLabelWin);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                JLabel jLabel = new JLabel(new ImageIcon(path + data[i][j] + ".jpg"));
                jLabel.setBounds(j * 105 + X, i * 105 + Y, 105, 105);
                jLabel.setBorder(new BevelBorder(BevelBorder.RAISED));
                this.getContentPane().add(jLabel);
            }
        }

        ImageIcon bg = new ImageIcon("image/background.png");
        JLabel background = new JLabel(bg);
        background.setBounds(40, 40, bg.getIconWidth(), bg.getIconHeight());
        this.getContentPane().add(background);

        this.getContentPane().repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == 65) {
            this.getContentPane().removeAll();
            JLabel stepCount = new JLabel("步数：" + step);
            stepCount.setBounds(50, 30, 100, 20);
            this.getContentPane().add(stepCount);
            JLabel jLabel = new JLabel(new ImageIcon(path + "all.jpg"));
            jLabel.setBounds(X, Y, 420, 420);
            this.getContentPane().add(jLabel);
            JLabel background = new JLabel(new ImageIcon("image/background.png"));
            background.setBounds(40, 40, 508, 560);
            this.getContentPane().add(background);
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        //左：37 上：38 右：39 下：40
        int code = e.getKeyCode();
        if (code == 37) {
            if (y == 3) return;
            data[x][y] = data[x][y + 1];
            data[x][y + 1] = 0;
            y++;
            step++;
            initImage();
            System.out.println("左键按下");
        } else if (code == 38) {
            if (x == 3) return;
            data[x][y] = data[x + 1][y];
            data[x + 1][y] = 0;
            x++;
            step++;
            initImage();
            System.out.println("上键按下");
        } else if (code == 39) {
            if (y == 0) return;
            data[x][y] = data[x][y - 1];
            data[x][y - 1] = 0;
            y--;
            step++;
            initImage();
            System.out.println("右键按下");
        } else if (code == 40) {
            if (x == 0) return;
            data[x][y] = data[x - 1][y];
            data[x - 1][y] = 0;
            x--;
            step++;
            initImage();
            System.out.println("下键按下");
        } else if (code == 65) {
            initImage();
            System.out.println("A键按下");
        } else if (code == 87) {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    data[i][j] = WIN[i][j];
                }
            }
            initImage();
            System.out.println("W键按下");
        }

        //判断胜利
        if (isVictory()) {
            victory();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == replayItem) {
            //重新开始游戏
            initData();
            initImage();
            this.addKeyListener(this);
            System.out.println("重新开始");
        } else if (obj == reLoginItem) {
            //重新登陆
            this.setVisible(false);
            //进入游戏
            new LoginJFrame();
            System.out.println("重新登陆");
        } else if (obj == closeItem) {
            //退出游戏
            System.exit(0);
        } else if (obj == animalImageItem) {
            path = "image\\animal\\animal" + (int) (Math.random() * 8 + 1) + "\\";
            initData();
            initImage();
            System.out.println("切换动物图片");
        } else if (obj == girlImageItem) {
            path = "image\\girl\\girl" + (int) (Math.random() * 11 + 1) + "\\";
            initData();
            initImage();
            System.out.println("切换美女图片");
        } else if (obj == accountItem) {
            //显示创作者信息
            //创建对话框对象（类似JFrame）
            JDialog jDialog = new JDialog();
            jDialog.setBounds(0, 0, 300, 300);
            jDialog.setAlwaysOnTop(true);
            //是否只允许操作此对话框
            jDialog.setModal(true);

            JLabel jLabel = new JLabel(new ImageIcon("image/about.jpg"));
            jLabel.setBounds(0, 0, 258, 258);
            //将图像添加到对话框
            jDialog.getContentPane().add(jLabel);

            jDialog.setVisible(true);
            System.out.println("公众号");
        }
    }
}
