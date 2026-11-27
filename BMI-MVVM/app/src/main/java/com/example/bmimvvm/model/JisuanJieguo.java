package com.example.bmimvvm.model; // 【不能改】包名必须和文件夹一致。

// 【能改】类名 JisuanJieguo 意思是“计算结果”。它只装结果，自己不算数。
public class JisuanJieguo {

    // 【不能改】enum 是 Java 关键字，表示一组固定选项。
    // 【能改】Dengji 和下面六个词是我们起的。换等级时改这里，并同时改 strings.xml 里的中文。
    public enum Dengji {
        YANZHONG_PIANSHOU, // 【能改】严重偏瘦。
        PIANSHOU, // 【能改】偏瘦。
        ZHENGCHANG, // 【能改】正常。
        CHAOZHONG, // 【能改】超重。
        FEIPANG, // 【能改】肥胖。
        YANZHONG_CHAOZHONG // 【能改】严重超重。
    }

    private final double zhishu; // 【能改】BMI 数字。double 是带小数的数字，这个词不能改。
    private final int nianling; // 【能改】年龄。int 是整数，这个词不能改。
    private final String xingbie; // 【能改】性别，里面是 nan 或 nv。String 是文字，这个词不能改。
    private final boolean shiChengren; // 【能改】true 表示成人。boolean 只能是 true 或 false，这个词不能改。
    private final Dengji dengji; // 【能改】上面六个等级里的一个。

    // 【能改】五个值必须一起放进来。参数名字可以改，但调用的地方要一起改。
    public JisuanJieguo(double zhishu, int nianling, String xingbie, boolean shiChengren, Dengji dengji) {
        this.zhishu = zhishu; // 【不能改】this 表示这个对象自己。
        this.nianling = nianling; // 【不能改】把传进来的年龄存好。
        this.xingbie = xingbie; // 【不能改】把传进来的性别存好。
        this.shiChengren = shiChengren; // 【不能改】把是不是成人存好。
        this.dengji = dengji; // 【不能改】把等级存好。
    }

    public double quZhishu() { return zhishu; } // 【能改】方法名。作用是把 BMI 数字交出去。
    public int quNianling() { return nianling; } // 【能改】方法名。作用是把年龄交出去。
    public String quXingbie() { return xingbie; } // 【能改】方法名。作用是把性别交出去。
    public boolean shiChengren() { return shiChengren; } // 【能改】方法名。作用是告诉别人是不是成人。
    public Dengji quDengji() { return dengji; } // 【能改】方法名。作用是把等级交出去。
}
