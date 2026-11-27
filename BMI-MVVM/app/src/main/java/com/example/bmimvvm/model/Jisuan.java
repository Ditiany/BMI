package com.example.bmimvvm.model; // 【不能改】包名必须和文件夹一致。

// 【能改】类名 Jisuan 意思是“计算”。换题目时，主要改这个文件里的公式和 if 的数字。
public class Jisuan {

    // 【不能改】public static 表示别的文件不用先 new，可以直接写 Jisuan.suan(...)。
    // 【不能改】throws ShuruCuowu 表示这个方法可能抛出输入错误。
    // 【能改】四个参数是身高、体重、年龄、性别的文字。
    public static JisuanJieguo suan(String shengaoWenzi, String tizhongWenzi,
                                     String nianlingWenzi, String xingbie) throws ShuruCuowu {
        if (shiKong(shengaoWenzi) || shiKong(tizhongWenzi) || shiKong(nianlingWenzi)) { // 【能改】三个框有一个空着。
            throw new ShuruCuowu("KONG"); // 【能改】代号 KONG。界面靠这个词显示“请填写”。throw 这个词不能改。
        }
        if (shiKong(xingbie)) { // 【能改】没选性别。
            throw new ShuruCuowu("XINGBIE"); // 【能改】代号 XINGBIE。
        }

        try { // 【不能改】try 表示准备抓住“文字不是数字”这种错误。
            double shengaoCm = Double.parseDouble(shengaoWenzi); // 【不能改】parseDouble 把文字变成小数。【能改】变量名。
            double tizhongKg = Double.parseDouble(tizhongWenzi); // 【不能改】把体重文字变成数字。
            int nianling = Integer.parseInt(nianlingWenzi); // 【不能改】parseInt 把文字变成整数。

            // 【能改】这几个范围数字。身高 50 到 250，体重 10 到 350，年龄 1 到 120。
            if (shengaoCm < 50 || shengaoCm > 250 || tizhongKg < 10
                    || tizhongKg > 350 || nianling < 1 || nianling > 120) {
                throw new ShuruCuowu("SHUZI"); // 【能改】代号 SHUZI，表示数字不在范围内。
            }

            double shengaoMi = shengaoCm / 100.0; // 【能改】厘米换成米。100 是换算，BMI 要用米。
            double zhishu = tizhongKg / (shengaoMi * shengaoMi); // 【能改】BMI 公式：体重 ÷ 身高的平方。换公式就改这一行。
            boolean chengren = nianling > 18; // 【能改】大于 18 岁算成人。18 可以按题目改。
            JisuanJieguo.Dengji dengji; // 【能改】准备装等级。

            if (chengren) { // 【能改】成人用这一套分界。
                if (zhishu < 18.5) { // 【能改】分界数字 18.5。
                    dengji = JisuanJieguo.Dengji.PIANSHOU; // 【能改】对应的等级。
                } else if (zhishu < 25.0) { // 【能改】分界数字 25。
                    dengji = JisuanJieguo.Dengji.ZHENGCHANG;
                } else if (zhishu < 30.0) { // 【能改】分界数字 30。
                    dengji = JisuanJieguo.Dengji.CHAOZHONG;
                } else {
                    dengji = JisuanJieguo.Dengji.FEIPANG;
                }
            } else { // 【能改】18 岁及以下用这一套分界。
                if (zhishu < 16.0) { // 【能改】分界数字。
                    dengji = JisuanJieguo.Dengji.YANZHONG_PIANSHOU;
                } else if (zhishu < 18.5) {
                    dengji = JisuanJieguo.Dengji.PIANSHOU;
                } else if (zhishu < 24.0) {
                    dengji = JisuanJieguo.Dengji.ZHENGCHANG;
                } else if (zhishu < 28.0) {
                    dengji = JisuanJieguo.Dengji.CHAOZHONG;
                } else {
                    dengji = JisuanJieguo.Dengji.YANZHONG_CHAOZHONG;
                }
            }
            return new JisuanJieguo(zhishu, nianling, xingbie, chengren, dengji); // 【不能改】return 把装好的结果交回去。
        } catch (NumberFormatException exception) { // 【不能改】NumberFormatException 是 Java 自带的，文字不是数字时出现。
            throw new ShuruCuowu("SHUZI"); // 【能改】也当成数字不合法。
        }
    }

    private static boolean shiKong(String wenzi) { // 【能改】方法名 shiKong 意思是“是空的”。
        return wenzi == null || wenzi.trim().isEmpty(); // 【不能改】null 表示没有这串字。trim 去掉首尾空格。isEmpty 表示一个字都没有。
    }
}
