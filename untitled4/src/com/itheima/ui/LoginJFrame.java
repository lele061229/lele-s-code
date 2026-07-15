package com.itheima.ui;

import javax.swing.*;

public class LoginJFrame extends JFrame {
    //规定：表示登录界面，与登录相关的都写在这里


            public LoginJFrame(){
                //在创建登录界面的时候，同时给这个界面去设置一些信息
                //比如：宽高直接展示出来
                this.setSize(488,430);
                //设置界面的标题
                this.setTitle("拼图 登录");
                //设置界面置顶
                this.setAlwaysOnTop(true);
                //设置界面居中
                this.setLocationRelativeTo(null);
                //设置游戏的关闭模式
                this.setDefaultCloseOperation(3);
                //让界面显示出来，建议放到最后
                this.setVisible(true);
            }
}
