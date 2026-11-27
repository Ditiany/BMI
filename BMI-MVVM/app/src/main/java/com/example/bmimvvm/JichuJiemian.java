package com.example.bmimvvm; // 【不能改】包名必须和文件夹一致。

import android.content.ClipData; // 【不能改】复制到剪贴板时用的数据包。
import android.content.ClipboardManager; // 【不能改】安卓的剪贴板。
import android.content.Context; // 【不能改】用来取剪贴板服务。
import android.graphics.Color; // 【不能改】设置文字颜色。
import android.os.Bundle; // 【不能改】用来在旋转屏幕时临时保存输入。
import android.view.ContextMenu; // 【不能改】长按弹出的菜单。
import android.view.Gravity; // 【不能改】文字靠左还是居中。
import android.view.Menu; // 【不能改】右上角菜单。
import android.view.MenuItem; // 【不能改】菜单里的一项。
import android.view.View; // 【不能改】所有控件的父类。
import android.widget.Button; // 【不能改】按钮。
import android.widget.EditText; // 【不能改】输入框。
import android.widget.RadioGroup; // 【不能改】单选组，这里用来选男女。
import android.widget.TextView; // 【不能改】只显示文字的控件。
import android.widget.Toast; // 【不能改】屏幕底部短提示。

import androidx.appcompat.app.AlertDialog; // 【不能改】弹出的“关于”对话框。
import androidx.appcompat.app.AppCompatActivity; // 【不能改】带标题栏的界面基类。

import com.example.bmimvvm.model.JisuanJieguo; // 【不能改】计算结果。
import com.example.bmimvvm.viewmodel.JiemianZhuangtai; // 【不能改】建议状态的四个词。

// 【能改】类名 JichuJiemian 意思是“基础界面”。它负责找控件、显示结果、菜单。
// 【不能改】abstract 表示这个类自己不能直接打开，必须由 ZhuJiemian 继承。
// 【不能改】extends AppCompatActivity 不能改，不然就不是一个安卓界面。
public abstract class JichuJiemian extends AppCompatActivity {
    protected EditText shuruShengao; // 【能改】身高输入框。protected 表示子类也能用。
    protected EditText shuruTizhong; // 【能改】体重输入框。
    protected EditText shuruNianling; // 【能改】年龄输入框。
    protected RadioGroup xuanzeXingbie; // 【能改】性别单选组。
    protected Button anniuJisuan; // 【能改】计算按钮。
    protected TextView wenziJieguo; // 【能改】结果文字，浅灰背景贴在它上面。

    @Override // 【不能改】表示覆盖父类的同名方法。
    protected void attachBaseContext(Context xinHuanjing) { // 【不能改】方法名是安卓规定的，界面创建前调用。不能改名。
        super.attachBaseContext(YuyanBangzhu.bao(xinHuanjing)); // 【不能改】super 调用父类。这里把语言包进去。
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) { // 【不能改】onCreate 是界面打开时安卓调用的，不能改名。
        super.onCreate(savedInstanceState); // 【不能改】必须先调用父类。
        setContentView(R.layout.activity_main); // 【不能改】把 activity_main.xml 显示出来。文件名要和 res/layout 里的一致。
        setTitle(R.string.yingyong_ming); // 【能改】标题用的字符串代号。R.string. 这个前缀不能改。

        shuruShengao = findViewById(R.id.shuru_shengao); // 【不能改】findViewById 按 id 找控件。id 必须和 xml 里的一样。
        shuruTizhong = findViewById(R.id.shuru_tizhong); // 【不能改】找到体重框。
        shuruNianling = findViewById(R.id.shuru_nianling); // 【不能改】找到年龄框。
        xuanzeXingbie = findViewById(R.id.xuanze_xingbie); // 【不能改】找到性别组。
        anniuJisuan = findViewById(R.id.anniu_jisuan); // 【不能改】找到计算按钮。
        wenziJieguo = findViewById(R.id.wenzi_jieguo); // 【不能改】找到结果文字。

        registerForContextMenu(wenziJieguo); // 【不能改】允许在结果文字上长按出菜单。
        anniuJisuan.setOnClickListener(v -> dianJisuan()); // 【不能改】setOnClickListener 登记点击。点下去就调用 dianJisuan。

        if (savedInstanceState != null) { // 【不能改】旋转屏幕后，安卓会把上次临时保存的内容送回来。
            shuruShengao.setText(savedInstanceState.getString("shengao", "")); // 【能改】引号里的 shengao 是临时保存用的键，读写要一致。
            shuruTizhong.setText(savedInstanceState.getString("tizhong", "")); // 【能改】键名 tizhong。
            shuruNianling.setText(savedInstanceState.getString("nianling", "")); // 【能改】键名 nianling。
            int xuanZhong = savedInstanceState.getInt("xingbie_id", -1); // 【能改】键名 xingbie_id。-1 表示没有选中。
            if (xuanZhong != -1) { // 【不能改】确实有选中项才恢复。
                xuanzeXingbie.check(xuanZhong); // 【不能改】check 是选中某个单选按钮。
            }
            wenziJieguo.setText(savedInstanceState.getString("jieguo_wenzi", // 【能改】键名 jieguo_wenzi。
                    getString(R.string.jieguo_zhanwei))); // 【能改】没有保存过就显示占位说明。
            wenziJieguo.setTextColor(savedInstanceState.getInt("jieguo_yanse", Color.DKGRAY)); // 【能改】键名 jieguo_yanse。DKGRAY 是默认深灰。
        }
    }

    protected abstract void dianJisuan(); // 【能改】方法名。真正的计算在 ZhuJiemian 里写。abstract 表示这里只有名字，没有正文。
    protected abstract void dianChongzhi(); // 【能改】点重置时，子类还要清掉模型里的结果。
    protected abstract void dianQingchu(); // 【能改】长按清除报告时调用。

    protected String quShengao() { // 【能改】读出身高框里的字，并去掉首尾空格。
        return shuruShengao.getText().toString().trim(); // 【不能改】getText 取内容，toString 变成文字，trim 去空格。
    }

    protected String quTizhong() { // 【能改】读出体重。
        return shuruTizhong.getText().toString().trim();
    }

    protected String quNianling() { // 【能改】读出年龄。
        return shuruNianling.getText().toString().trim();
    }

    protected String quXingbie() { // 【能改】读出选中的性别。返回 nan、nv，或空字符串。
        int xuanZhong = xuanzeXingbie.getCheckedRadioButtonId(); // 【不能改】getCheckedRadioButtonId 得到选中项的 id。
        if (xuanZhong == R.id.xuanze_nan) return "nan"; // 【能改】"nan" 这个词要和 Jisuan、JiankangJianyi 里用的一致。
        if (xuanZhong == R.id.xuanze_nv) return "nv"; // 【能改】"nv" 同样要前后一致。
        return ""; // 【不能改】没选就返回空，后面会变成 XINGBIE 错误。
    }

    // 【能改】把结果和建议写进灰色区域。advice 相关参数来自界面模型。
    protected void xianshiBaogao(JisuanJieguo jieguo, String jianyiZhuangtai, String jianyi) {
        String zu = jieguo.shiChengren() ? getString(R.string.chengren) // 【能改】成人或青少年的中文，来自 strings.xml。
                : getString(R.string.qingshaonian);
        String dengjiWenzi = quDengjiWenzi(jieguo); // 【能改】等级对应的中文。
        String tou = getString(R.string.jieguo_geshi, jieguo.quZhishu(), zu, dengjiWenzi); // 【不能改】按 jieguo_geshi 的空位填：数字、成人/青少年、等级。
        wenziJieguo.setText(tou + "\n\n" + zuJianyi(jianyiZhuangtai, jianyi)); // 【不能改】\n\n 是空一行。后面接上建议。
        wenziJieguo.setGravity(Gravity.START | Gravity.TOP); // 【不能改】文字靠左上。START 是左，TOP 是上。

        switch (jieguo.quDengji()) { // 【不能改】switch 按等级选颜色。
            case ZHENGCHANG: // 【能改】正常用绿色。
                wenziJieguo.setTextColor(Color.rgb(46, 125, 50)); // 【能改】三个数字是红、绿、蓝，0 到 255。
                break; // 【不能改】break 表示这个分支结束。
            case CHAOZHONG: // 【能改】超重用橙色。
                wenziJieguo.setTextColor(Color.rgb(190, 115, 0));
                break;
            default: // 【不能改】其余等级用红色。
                wenziJieguo.setTextColor(Color.rgb(198, 40, 40));
                break;
        }
    }

    private String zuJianyi(String jianyiZhuangtai, String jianyi) { // 【能改】根据建议状态拼出要显示的那段字。
        if (JiemianZhuangtai.JIANYI_CHENGGONG.equals(jianyiZhuangtai) // 【不能改】成功而且文字不是空的。
                && jianyi != null && !jianyi.trim().isEmpty()) {
            return getString(R.string.jianyi_biaoqian) + "\n" + jianyi.trim(); // 【能改】标题来自 strings.xml，正文来自网站。
        }
        if (JiemianZhuangtai.JIANYI_SHIBAI.equals(jianyiZhuangtai)) { // 【不能改】失败。
            return getString(R.string.jianyi_shibai); // 【能改】失败时的中文在 strings.xml。
        }
        return getString(R.string.jianyi_jiazai); // 【能改】其他情况显示“正在获取”。
    }

    private String quDengjiWenzi(JisuanJieguo jieguo) { // 【能改】等级枚举翻译成 strings.xml 里的句子。
        switch (jieguo.quDengji()) {
            case YANZHONG_PIANSHOU:
                return getString(R.string.yanzhong_pianshou); // 【能改】字符串代号。改代号时 xml 和这里要一起改。
            case PIANSHOU:
                return getString(R.string.pianshou);
            case ZHENGCHANG:
                return getString(R.string.zhengchang);
            case CHAOZHONG:
                return getString(R.string.chaozhong);
            case FEIPANG:
                return getString(R.string.feipang);
            case YANZHONG_CHAOZHONG:
                return getString(R.string.yanzhong_chaozhong);
            default:
                return "";
        }
    }

    protected void xianshiCuowu(String cuowuDaihao) { // 【能改】按代号显示哪句错误。
        if ("KONG".equals(cuowuDaihao)) { // 【能改】代号必须和 Jisuan 里 throw 的词一致。
            wenziJieguo.setText(R.string.cuowu_kong); // 【能改】对应的中文在 strings.xml。
        } else if ("XINGBIE".equals(cuowuDaihao)) {
            wenziJieguo.setText(R.string.cuowu_xingbie);
        } else {
            wenziJieguo.setText(R.string.cuowu_shuzi); // 【能改】SHUZI 以及其他不认识的代号都走这里。
        }
        wenziJieguo.setTextColor(Color.rgb(198, 40, 40)); // 【能改】错误用红色。
        wenziJieguo.setGravity(Gravity.CENTER); // 【不能改】文字居中。
    }

    protected void xianshiZhanwei() { // 【能改】恢复成还没计算时的说明。
        wenziJieguo.setText(R.string.jieguo_zhanwei);
        wenziJieguo.setTextColor(Color.DKGRAY); // 【不能改】Color.DKGRAY 是安卓自带的深灰。
        wenziJieguo.setGravity(Gravity.CENTER);
    }

    protected void qingkongShuru() { // 【能改】清空三个框和性别选择。不删语言记录。
        shuruShengao.setText(""); // 【不能改】setText("") 就是清空。
        shuruTizhong.setText("");
        shuruNianling.setText("");
        xuanzeXingbie.clearCheck(); // 【不能改】clearCheck 取消单选。
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) { // 【不能改】方法名是安卓规定的，旋转屏幕前调用。
        outState.putString("shengao", quShengao()); // 【能改】键名要和 onCreate 里读的键名一样。
        outState.putString("tizhong", quTizhong());
        outState.putString("nianling", quNianling());
        outState.putInt("xingbie_id", xuanzeXingbie.getCheckedRadioButtonId());
        outState.putString("jieguo_wenzi", wenziJieguo.getText().toString());
        outState.putInt("jieguo_yanse", wenziJieguo.getCurrentTextColor()); // 【不能改】getCurrentTextColor 取出当前字的颜色。
        super.onSaveInstanceState(outState); // 【不能改】最后交给父类。
    }

    @Override
    public boolean onCreateOptionsMenu(Menu caidan) { // 【不能改】方法名是安卓规定的，创建右上角菜单。
        getMenuInflater().inflate(R.menu.main_menu, caidan); // 【不能改】inflate 把 main_menu.xml 装进菜单。
        return true; // 【不能改】true 表示这个菜单我们自己处理了。
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem xiang) { // 【不能改】方法名是安卓规定的，某个菜单项被点了。
        int id = xiang.getItemId(); // 【不能改】取出这一项的 id。
        if (id == R.id.caidan_yuyan) { // 【能改】id 必须和 menu xml 里的一样。
            YuyanBangzhu.qiehuanyuyan(this); // 【能改】切换中英文。
            return true;
        } else if (id == R.id.caidan_chongzhi) {
            qingkongShuru(); // 【能改】清空输入框。
            dianChongzhi(); // 【能改】让子类清掉计算结果。
            xianshiZhanwei(); // 【能改】结果区回到说明文字。
            return true;
        } else if (id == R.id.caidan_guanyu) {
            new AlertDialog.Builder(this) // 【不能改】Builder 用来拼一个对话框。
                    .setTitle(R.string.guanyu_biaoti) // 【能改】标题字符串。
                    .setMessage(R.string.guanyu_neirong) // 【能改】内容字符串。
                    .setPositiveButton(android.R.string.ok, null) // 【不能改】android.R.string.ok 是系统自带的“确定”。
                    .show(); // 【不能改】show 才真正弹出来。
            return true;
        }
        return super.onOptionsItemSelected(xiang); // 【不能改】不认识的菜单项交给父类。
    }

    @Override
    public void onCreateContextMenu(ContextMenu caidan, View kongjian, // 【不能改】方法名是安卓规定的，创建长按菜单。
                                    ContextMenu.ContextMenuInfo xinxi) {
        super.onCreateContextMenu(caidan, kongjian, xinxi); // 【不能改】先交给父类。
        if (kongjian.getId() == R.id.wenzi_jieguo) { // 【不能改】只有长按结果文字才弹出。
            getMenuInflater().inflate(R.menu.context_menu, caidan); // 【不能改】装进 context_menu.xml。
        }
    }

    @Override
    public boolean onContextItemSelected(MenuItem xiang) { // 【不能改】方法名是安卓规定的，长按菜单的一项被点了。
        int id = xiang.getItemId();
        if (id == R.id.changan_fuzhi) { // 【能改】id 要和 context_menu.xml 一致。
            String wenzi = wenziJieguo.getText().toString(); // 【不能改】取出当前结果的全部文字。
            ClipboardManager jiantieban = // 【不能改】取得系统剪贴板。
                    (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (jiantieban != null) { // 【不能改】没有剪贴板就不复制。
                jiantieban.setPrimaryClip(ClipData.newPlainText("jieguo", wenzi)); // 【能改】第一个参数只是剪贴板里的标签。
                Toast.makeText(this, R.string.tishi_yifuzhi, Toast.LENGTH_SHORT).show(); // 【不能改】LENGTH_SHORT 是短时间显示。
            }
            return true;
        } else if (id == R.id.changan_qingchu) {
            dianQingchu(); // 【能改】清掉模型里的结果。
            xianshiZhanwei(); // 【能改】界面回到占位说明。输入框不动。
            return true;
        }
        return super.onContextItemSelected(xiang); // 【不能改】其他项交给父类。
    }
}
