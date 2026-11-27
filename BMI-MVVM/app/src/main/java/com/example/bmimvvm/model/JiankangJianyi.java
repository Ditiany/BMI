package com.example.bmimvvm.model; // 【不能改】包名必须和文件夹一致。

import com.example.bmimvvm.BuildConfig; // 【不能改】BuildConfig 是编译时自动生成的，用来读取密钥。

import org.json.JSONArray; // 【不能改】组 JSON 数组的工具。
import org.json.JSONObject; // 【不能改】组 JSON 对象的工具。

import java.io.BufferedReader; // 【不能改】一行一行读网站返回的文字。
import java.io.InputStream; // 【不能改】网站返回的数据流。
import java.io.InputStreamReader; // 【不能改】把数据流变成文字。
import java.io.OutputStream; // 【不能改】发给网站的数据流。
import java.net.HttpURLConnection; // 【不能改】安卓发网络请求的类。
import java.net.URL; // 【不能改】网址。
import java.nio.charset.StandardCharsets; // 【不能改】UTF-8 编码，保证中文不乱。
import java.util.Locale; // 【不能改】语言地区工具。

// 【能改】类名 JiankangJianyi 意思是“健康建议”。它负责问 DeepSeek，不算 BMI。
public class JiankangJianyi {
    private static final String WANGZHI = "https://api.deepseek.com/chat/completions"; // 【不能改】这是 DeepSeek 的固定地址，改了就连不上。
    private static final String MOXING = "deepseek-chat"; // 【不能改】模型名字是网站规定的。换模型才改，而且必须是网站真实存在的名字。

    // 【能改】方法名 quJianyi。jieguo 是算好的 BMI，yuyan 是 zh 或 en。
    public String quJianyi(JisuanJieguo jieguo, String yuyan) throws Exception {
        String miyao = BuildConfig.MIYAO == null ? "" : BuildConfig.MIYAO.trim(); // 【不能改】从编译结果里拿密钥。密钥本身写在 local.properties，不要写在这里。
        if (miyao.isEmpty()) { // 【不能改】没有密钥就不能发请求。
            throw new IllegalStateException("MEIYOU_MIYAO"); // 【能改】代号。IllegalStateException 这个类名不能改。
        }

        boolean zhongwen = yuyan != null && yuyan.toLowerCase(Locale.ROOT).startsWith("zh"); // 【不能改】判断要不要中文回复。
        String huifuYuyan = zhongwen ? "Simplified Chinese" : "English"; // 【能改】告诉网站用哪种语言回答。问号冒号是 Java 的三元写法，不能删掉问号冒号的结构。
        String xitongHua = "Give brief health advice from the BMI, age and gender. " // 【能改】发给网站的系统说明。想改语气就改这句英文。
                + "Reply in " + huifuYuyan + " only, in 3 short sentences.";
        String yonghuHua = String.format(Locale.US, // 【不能改】format 是按格式填空。Locale.US 保证小数点是点。
                "BMI: %.2f\nAge: %d\nGender: %s\nGroup: %s\nCategory: %s", // 【能改】发给网站的内容格式。%.2f 是两位小数，%d 是整数，%s 是文字。
                jieguo.quZhishu(), // 【不能改】第 1 个空：BMI。
                jieguo.quNianling(), // 【不能改】第 2 个空：年龄。
                "nv".equals(jieguo.quXingbie()) ? "female" : "male", // 【能改】界面用 nv/nan，发给网站时换成 female/male，网站更懂。
                jieguo.shiChengren() ? "adult" : "youth", // 【能改】成人或青少年的英文，只发给网站。
                dengjiYingwen(jieguo.quDengji())); // 【能改】等级的英文，只发给网站。

        JSONObject shenti = new JSONObject(); // 【不能改】请求正文。JSONObject 是固定类名。
        shenti.put("model", MOXING); // 【不能改】"model" 这个键是网站规定的，不能改成拼音。
        shenti.put("temperature", 0.7); // 【能改】0.7 控制回答随机程度，0 到 1。键名 temperature 不能改。
        shenti.put("max_tokens", 220); // 【能改】回答最长大约 220 个词。键名不能改。
        shenti.put("stream", false); // 【不能改】false 表示一次性拿完整回答。键名 stream 不能改。
        JSONArray xiaoxi = new JSONArray(); // 【不能改】消息列表。
        xiaoxi.put(new JSONObject().put("role", "system").put("content", xitongHua)); // 【不能改】role 和 content 是网站规定的键。system 表示系统说明。
        xiaoxi.put(new JSONObject().put("role", "user").put("content", yonghuHua)); // 【不能改】user 表示用户问题。
        shenti.put("messages", xiaoxi); // 【不能改】键名 messages 不能改。

        byte[] neirong = shenti.toString().getBytes(StandardCharsets.UTF_8); // 【不能改】把 JSON 变成要发送的字节。
        HttpURLConnection lianjie = (HttpURLConnection) new URL(WANGZHI).openConnection(); // 【不能改】打开连接。
        try { // 【不能改】无论成功失败，最后都要断开连接。
            lianjie.setConnectTimeout(15000); // 【能改】连接最多等 15 秒。15000 的单位是毫秒。
            lianjie.setReadTimeout(30000); // 【能改】读取最多等 30 秒。
            lianjie.setDoOutput(true); // 【不能改】true 表示我们要往外发送数据。
            lianjie.setRequestMethod("POST"); // 【不能改】POST 是网站要求的方法，不能改成 GET。
            lianjie.setRequestProperty("Content-Type", "application/json; charset=utf-8"); // 【不能改】告诉网站正文是 JSON。
            lianjie.setRequestProperty("Authorization", "Bearer " + miyao); // 【不能改】Bearer 后面必须是密钥。Authorization 这个键不能改。
            lianjie.setRequestProperty("Accept", "application/json"); // 【不能改】希望网站返回 JSON。
            OutputStream shuchu = lianjie.getOutputStream(); // 【不能改】拿到发送口。
            shuchu.write(neirong); // 【不能改】把正文发出去。
            shuchu.flush(); // 【不能改】把缓冲里剩下的也发出去。
            shuchu.close(); // 【不能改】关闭发送口。

            int zhuangtaiMa = lianjie.getResponseCode(); // 【不能改】网站返回的状态码。200 到 299 表示成功。
            InputStream liu = zhuangtaiMa >= 200 && zhuangtaiMa < 300 // 【不能改】成功读正常结果，失败读错误说明。
                    ? lianjie.getInputStream() : lianjie.getErrorStream();
            String huifu = duQuanbu(liu); // 【能改】方法名 duQuanbu，把流读成一整段文字。
            if (zhuangtaiMa < 200 || zhuangtaiMa >= 300) { // 【不能改】不是成功状态码。
                throw new IllegalStateException("HTTP " + zhuangtaiMa); // 【不能改】把状态码放进错误里，方便看。
            }
            String jianyi = new JSONObject(huifu) // 【不能改】下面四级是 DeepSeek 返回 JSON 的固定结构，键名不能改。
                    .getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .optString("content", "")
                    .trim();
            if (jianyi.isEmpty()) { // 【不能改】网站没给文字。
                throw new IllegalStateException("KONG"); // 【能改】代号。
            }
            return jianyi; // 【不能改】把建议交回界面。
        } finally { // 【不能改】finally 里的代码无论成败都会执行。
            lianjie.disconnect(); // 【不能改】断开网络连接。
        }
    }

    // 【能改】把等级翻成英文，只给网站看。界面上的中文不在这里。
    private static String dengjiYingwen(JisuanJieguo.Dengji dengji) {
        switch (dengji) { // 【不能改】switch 按等级挑一句。
            case YANZHONG_PIANSHOU:
                return "severely underweight"; // 【能改】发给网站的英文。
            case PIANSHOU:
                return "underweight";
            case ZHENGCHANG:
                return "normal";
            case CHAOZHONG:
                return "overweight";
            case FEIPANG:
                return "obese";
            case YANZHONG_CHAOZHONG:
                return "severely overweight";
            default:
                return ""; // 【不能改】default 是 switch 里没对上时走的分支。
        }
    }

    private static String duQuanbu(InputStream liu) throws Exception { // 【能改】方法名。把输入流全部读出来。
        if (liu == null) { // 【不能改】没有流就返回空文字。
            return "";
        }
        BufferedReader duzhe = new BufferedReader( // 【不能改】用 UTF-8 读。
                new InputStreamReader(liu, StandardCharsets.UTF_8));
        StringBuilder quanbu = new StringBuilder(); // 【不能改】用来拼接每一行。
        String yiHang; // 【能改】变量名，表示当前这一行。
        while ((yiHang = duzhe.readLine()) != null) { // 【不能改】读到没有下一行为止。
            quanbu.append(yiHang); // 【不能改】把这一行接上去。
        }
        duzhe.close(); // 【不能改】关闭读取器。
        return quanbu.toString(); // 【不能改】变成一段普通文字返回。
    }
}
