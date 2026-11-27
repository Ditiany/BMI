package com.example.bmimvvm; // 【不能改】这个类在最外层包里，不在 model 文件夹。

import android.content.Context; // 【不能改】安卓的环境，用来取记录和资源。
import android.content.SharedPreferences; // 【不能改】安卓自带的小记录本，关掉软件还在。
import android.content.res.Configuration; // 【不能改】当前的语言和屏幕配置。
import android.os.Build; // 【不能改】用来判断手机系统版本。
import java.util.Locale; // 【不能改】语言标签，例如 zh-CN、en。

// 【能改】类名 YuyanBangzhu 意思是“语言帮助”。它只负责记住并切换中英文。
public final class YuyanBangzhu { // 【不能改】final 加在类上，表示不能再被别的类继承。
    private static final String BENZI = "bmi_jiyi"; // 【能改】记录本的文件名。改了之后，旧的语言记录就读不到了。
    private static final String JIAN = "yuyan"; // 【能改】记录本里这一条的名字。

    private YuyanBangzhu() {} // 【不能改】私有构造方法。这个类只用静态方法，不让别人 new。

    public static Context bao(Context huanjing) { // 【能改】方法名 bao。在界面创建前，把语言包进环境里。
        SharedPreferences benzi = huanjing.getSharedPreferences(BENZI, Context.MODE_PRIVATE); // 【不能改】MODE_PRIVATE 表示只有这个软件能读。
        String yuyan = benzi.getString(JIAN, ""); // 【不能改】getString 读取。第二个参数是没有记录时的默认值。
        if (yuyan == null || yuyan.isEmpty()) { // 【不能改】没记过语言，就用手机系统语言。
            return huanjing;
        }
        Locale diqu = Locale.forLanguageTag(yuyan); // 【不能改】forLanguageTag 把 zh-CN 这种文字变成语言对象。
        Locale.setDefault(diqu); // 【不能改】设成默认语言。
        Configuration peizhi = new Configuration(huanjing.getResources().getConfiguration()); // 【不能改】复制一份当前配置再改，避免改坏原来的。
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) { // 【不能改】安卓 7 及以上用新写法。N 就是安卓 7。
            peizhi.setLocale(diqu); // 【不能改】新写法设置语言。
        } else {
            //noinspection deprecation // 【不能改】告诉编辑器：下面这一行是旧写法，不要标成错误。
            peizhi.locale = diqu; // 【不能改】安卓 7 以前只能这样写。
        }
        return huanjing.createConfigurationContext(peizhi); // 【不能改】用新配置生成一个环境交回去。
    }

    public static String jianyiYuyan(Context huanjing) { // 【能改】给健康建议用的语言，只返回 zh 或 en。
        String yuyan = quYuyan(huanjing); // 【能改】先取出完整语言标签。
        if (yuyan.toLowerCase(Locale.ROOT).startsWith("zh")) { // 【不能改】以 zh 开头就是中文。
            return "zh"; // 【能改】交给建议模块的代号。JiankangJianyi 里用它判断。
        }
        return "en"; // 【能改】否则用英文。
    }

    private static String quYuyan(Context huanjing) { // 【能改】优先用记下的语言，没有就用系统语言。
        SharedPreferences benzi = huanjing.getSharedPreferences(BENZI, Context.MODE_PRIVATE); // 【不能改】打开同一本记录。
        String jiu = benzi.getString(JIAN, ""); // 【不能改】读出记下的语言。
        if (jiu != null && !jiu.isEmpty()) { // 【不能改】记过就直接用。
            return jiu;
        }
        Configuration peizhi = huanjing.getResources().getConfiguration(); // 【不能改】拿系统配置。
        Locale xitong;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) { // 【不能改】安卓 7 及以上。
            xitong = peizhi.getLocales().get(0); // 【不能改】取系统语言列表里的第一个。
        } else {
            //noinspection deprecation
            xitong = peizhi.locale; // 【不能改】旧系统的写法。
        }
        if (xitong == null) { // 【不能改】极端情况下没有系统语言。
            return "en";
        }
        String biaoqian = xitong.toLanguageTag(); // 【不能改】变成 zh-CN 这种文字。
        return biaoqian == null || biaoqian.isEmpty() ? xitong.getLanguage() : biaoqian; // 【不能改】没有标签就只用语言代码。
    }

    public static void qiehuanyuyan(android.app.Activity huamian) { // 【能改】方法名。在中文和英文之间切换，然后重建界面。
        SharedPreferences benzi = huamian.getSharedPreferences(BENZI, Context.MODE_PRIVATE); // 【不能改】打开记录本。
        String dangqian = benzi.getString(JIAN, ""); // 【不能改】当前记下的语言。
        if (dangqian == null || dangqian.isEmpty()) { // 【不能改】还没记过，就先看系统语言。
            Locale xitong;
            Configuration peizhi = huamian.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                xitong = peizhi.getLocales().get(0);
            } else {
                //noinspection deprecation
                xitong = peizhi.locale;
            }
            dangqian = xitong == null ? "en" : xitong.getLanguage(); // 【不能改】没有系统语言就当英文。
        }
        String xiaYiGe = dangqian.toLowerCase(Locale.ROOT).startsWith("zh") ? "en" : "zh-CN"; // 【能改】中文的下一个是 en，英文的下一个是 zh-CN。
        benzi.edit().putString(JIAN, xiaYiGe).apply(); // 【不能改】edit 开始改，putString 写入，apply 马上记下。
        huamian.recreate(); // 【不能改】recreate 是安卓规定的，让这个画面按新语言重新打开。
    }
}
