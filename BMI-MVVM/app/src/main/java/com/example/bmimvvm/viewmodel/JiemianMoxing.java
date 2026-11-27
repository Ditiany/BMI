package com.example.bmimvvm.viewmodel; // 【不能改】包名必须和文件夹一致。

import androidx.lifecycle.LiveData; // 【不能改】界面用来观察数据变化的类型。
import androidx.lifecycle.MutableLiveData; // 【不能改】可以修改的 LiveData。
import androidx.lifecycle.ViewModel; // 【不能改】安卓的 ViewModel 基类。旋转屏幕时它还在。

import com.example.bmimvvm.model.JiankangJianyi; // 【不能改】健康建议类。
import com.example.bmimvvm.model.Jisuan; // 【不能改】计算类。
import com.example.bmimvvm.model.JisuanJieguo; // 【不能改】结果类。
import com.example.bmimvvm.model.ShuruCuowu; // 【不能改】输入错误类。

import java.util.concurrent.ExecutorService; // 【不能改】线程池的类型。
import java.util.concurrent.Executors; // 【不能改】创建线程池的工具。

// 【能改】类名 JiemianMoxing 意思是“界面模型”。它连接计算、建议和界面。
// 【不能改】extends ViewModel 不能改，不然旋转屏幕时数据会丢。
public class JiemianMoxing extends ViewModel {
    private final MutableLiveData<JiemianZhuangtai> zhuangtai = // 【不能改】MutableLiveData 用来通知界面刷新。
            new MutableLiveData<>(JiemianZhuangtai.kong()); // 【能改】一开始是空状态。
    private final JiankangJianyi jianyiKu = new JiankangJianyi(); // 【能改】变量名。负责问网站。
    private final ExecutorService xiancheng = Executors.newSingleThreadExecutor(); // 【不能改】网络不能在界面线程上做，所以单独开一条线程。
    private int qingqiuHao = 0; // 【能改】每请求一次加 1。旧请求回来时如果号码对不上，就丢掉，避免覆盖新结果。

    public LiveData<JiemianZhuangtai> quZhuangtai() { // 【能改】方法名。界面用它来监听。
        return zhuangtai; // 【不能改】返回那个可观察的状态。
    }

    // 【能改】方法名 suan。五个参数是身高、体重、年龄、性别、语言的文字。
    public void suan(String shengao, String tizhong, String nianling, String xingbie, String yuyan) {
        try { // 【不能改】准备接住输入错误。
            JisuanJieguo jieguo = Jisuan.suan(shengao, tizhong, nianling, xingbie); // 【能改】调用计算。成功才继续要建议。
            qingqiuJianyi(jieguo, yuyan); // 【能改】去要健康建议。
        } catch (ShuruCuowu cuowu) { // 【不能改】输入不合格走这里。
            qingqiuHao++; // 【能改】让正在进行的旧建议作废。
            zhuangtai.setValue(new JiemianZhuangtai(null, cuowu.quDaihao(), null, // 【不能改】setValue 立刻通知界面。这里没有计算结果。
                    JiemianZhuangtai.JIANYI_KONGXIAN, yuyan));
        }
    }

    public void tongbuYuyan(String yuyan) { // 【能改】切换语言后，如果已经有结果，就用新语言再要一次建议。
        JiemianZhuangtai xianzai = zhuangtai.getValue(); // 【不能改】getValue 取出当前状态。
        if (xianzai == null || xianzai.quJieguo() == null || yuyan == null) { // 【不能改】没有结果就不用再要。
            return; // 【不能改】直接结束这个方法。
        }
        if (yuyan.equals(xianzai.quJianyiYuyan()) // 【不能改】语言没变，而且建议不是空闲，就不用重复要。
                && !JiemianZhuangtai.JIANYI_KONGXIAN.equals(xianzai.quJianyiZhuangtai())) {
            return;
        }
        qingqiuJianyi(xianzai.quJieguo(), yuyan); // 【能改】用新语言再要一次。
    }

    public void qingkongJieguo() { // 【能改】清空界面上的结果。
        qingqiuHao++; // 【能改】让还没回来的建议作废。
        zhuangtai.setValue(JiemianZhuangtai.kong()); // 【不能改】界面回到占位说明。
    }

    private void qingqiuJianyi(JisuanJieguo jieguo, String yuyan) { // 【能改】开始一次建议请求。
        final int hao = ++qingqiuHao; // 【不能改】final 表示这个号码在这条请求里不再变。先加 1 再记下。
        zhuangtai.setValue(new JiemianZhuangtai(jieguo, null, null, // 【不能改】先告诉界面：正在获取。
                JiemianZhuangtai.JIANYI_ZHENGZAI, yuyan));
        xiancheng.execute(() -> { // 【不能改】execute 把后面的代码放到后台线程。箭头是 Java 的简写。
            if (hao != qingqiuHao) { // 【能改】已经有更新的请求，这条就不要了。
                return;
            }
            try {
                String jianyi = jianyiKu.quJianyi(jieguo, yuyan); // 【能改】真正去问网站。这一步可能要几秒。
                if (hao == qingqiuHao) { // 【能改】回来时号码还是最新的，才更新界面。
                    zhuangtai.postValue(new JiemianZhuangtai(jieguo, null, jianyi, // 【不能改】postValue 是后台线程通知界面时用的。
                            JiemianZhuangtai.JIANYI_CHENGGONG, yuyan));
                }
            } catch (Exception cuowu) { // 【不能改】网络或网站出错。
                if (hao == qingqiuHao) {
                    zhuangtai.postValue(new JiemianZhuangtai(jieguo, null, null,
                            JiemianZhuangtai.JIANYI_SHIBAI, yuyan));
                }
            }
        });
    }

    @Override // 【不能改】表示这个方法是覆盖 ViewModel 里的同名方法。
    protected void onCleared() { // 【不能改】方法名 onCleared 是安卓规定的，界面彻底关掉时调用。不能改名。
        qingqiuHao++; // 【能改】让后台请求作废。
        xiancheng.shutdownNow(); // 【不能改】关掉线程。
    }
}
