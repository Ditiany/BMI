package com.example.bmimvvm; // 【不能改】包名必须和文件夹一致。清单文件里写的是 .ZhuJiemian，所以类名不能单独改。

import android.os.Bundle; // 【不能改】界面打开时安卓传进来的参数包。

import androidx.lifecycle.ViewModelProvider; // 【不能改】用来取得 JiemianMoxing。旋转屏幕后还是同一个。

import com.example.bmimvvm.viewmodel.JiemianMoxing; // 【不能改】界面模型。
import com.example.bmimvvm.viewmodel.JiemianZhuangtai; // 【不能改】界面状态。

// 【能改】类名 ZhuJiemian 意思是“主界面”。它只负责把按钮接到模型上。
// 【不能改】extends JichuJiemian 表示它拥有输入框、菜单和显示方法。
public class ZhuJiemian extends JichuJiemian {
    private JiemianMoxing jiemianMoxing; // 【能改】变量名。握住界面模型。

    @Override
    protected void onCreate(Bundle savedInstanceState) { // 【不能改】方法名不能改。
        super.onCreate(savedInstanceState); // 【不能改】先让父类把控件找好。
        jiemianMoxing = new ViewModelProvider(this).get(JiemianMoxing.class); // 【不能改】get 后面必须是模型的类。this 表示当前界面。
        jiemianMoxing.tongbuYuyan(YuyanBangzhu.jianyiYuyan(this)); // 【能改】打开时按当前语言同步一次建议。
        jiemianMoxing.quZhuangtai().observe(this, this::xianshiZhuangtai); // 【不能改】observe 表示状态一变就调用 xianshiZhuangtai。
    }

    private void xianshiZhuangtai(JiemianZhuangtai zhuangtai) { // 【能改】方法名。按状态决定显示结果、错误或占位说明。
        if (zhuangtai.quJieguo() != null) { // 【不能改】有计算结果。
            xianshiBaogao(zhuangtai.quJieguo(), zhuangtai.quJianyiZhuangtai(), zhuangtai.quJianyi()); // 【能改】这三个方法名要和模型、父类一致。
        } else if (zhuangtai.quCuowuDaihao() != null) { // 【不能改】没有结果，但有错误代号。
            xianshiCuowu(zhuangtai.quCuowuDaihao());
        } else {
            xianshiZhanwei(); // 【能改】什么都没有，显示占位说明。
        }
    }

    @Override
    protected void dianJisuan() { // 【不能改】这个名字必须和父类 abstract 方法一样，否则编译不过。
        jiemianMoxing.suan(quShengao(), quTizhong(), quNianling(), // 【能改】把四个输入和语言交给模型。
                quXingbie(), YuyanBangzhu.jianyiYuyan(this));
    }

    @Override
    protected void dianChongzhi() { // 【不能改】名字必须和父类一样。
        jiemianMoxing.qingkongJieguo(); // 【能改】清掉模型里的结果。
    }

    @Override
    protected void dianQingchu() { // 【不能改】名字必须和父类一样。
        jiemianMoxing.qingkongJieguo();
    }
}
