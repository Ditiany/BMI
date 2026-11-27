package com.example.bmimvvm.viewmodel; // 【不能改】包名必须和文件夹 viewmodel 一致。

import com.example.bmimvvm.model.JisuanJieguo; // 【不能改】用到计算结果这个类。import 这个词不能改。

// 【能改】类名 JiemianZhuangtai 意思是“界面状态”。它把结果、错误、建议装在一起交给界面。
public class JiemianZhuangtai {
    public static final String JIANYI_KONGXIAN = "KONGXIAN"; // 【能改】建议还没开始要。final 表示这个词不能在运行中被改掉。
    public static final String JIANYI_ZHENGZAI = "ZHENGZAI"; // 【能改】正在向网站要建议。
    public static final String JIANYI_CHENGGONG = "CHENGGONG"; // 【能改】建议已经拿到。
    public static final String JIANYI_SHIBAI = "SHIBAI"; // 【能改】建议没拿到。

    private final JisuanJieguo jieguo; // 【能改】算好的结果。失败时这里是 null，null 表示没有。
    private final String cuowuDaihao; // 【能改】输入错误代号。没有错误时是 null。
    private final String jianyi; // 【能改】网站返回的建议文字。
    private final String jianyiZhuangtai; // 【能改】上面四个状态词里的一个。
    private final String jianyiYuyan; // 【能改】要建议时用的语言，zh 或 en。

    public JiemianZhuangtai(JisuanJieguo jieguo, String cuowuDaihao, String jianyi,
                             String jianyiZhuangtai, String jianyiYuyan) { // 【能改】五个值一起放进来。
        this.jieguo = jieguo; // 【不能改】存结果。
        this.cuowuDaihao = cuowuDaihao; // 【不能改】存错误代号。
        this.jianyi = jianyi; // 【不能改】存建议。
        this.jianyiZhuangtai = jianyiZhuangtai; // 【不能改】存建议状态。
        this.jianyiYuyan = jianyiYuyan; // 【不能改】存语言。
    }

    public static JiemianZhuangtai kong() { // 【能改】做一个“什么都还没有”的状态。
        return new JiemianZhuangtai(null, null, null, JIANYI_KONGXIAN, null); // 【不能改】五个位置都空着，状态是空闲。
    }

    public JisuanJieguo quJieguo() { return jieguo; } // 【能改】取出计算结果。
    public String quCuowuDaihao() { return cuowuDaihao; } // 【能改】取出错误代号。
    public String quJianyi() { return jianyi; } // 【能改】取出建议文字。
    public String quJianyiZhuangtai() { return jianyiZhuangtai; } // 【能改】取出建议状态。
    public String quJianyiYuyan() { return jianyiYuyan; } // 【能改】取出建议语言。
}
