package com.example.bmimvvm.model; // 【不能改】包名必须和文件夹一致：java/com/example/bmimvvm/model。

// 【能改】类名 ShuruCuowu 是我们起的，意思是“输入错误”。
// 【不能改】extends Exception 是 Java 固定写法，表示这个类可以当作错误被抛出去。
public class ShuruCuowu extends Exception {

    private final String daihao; // 【能改】错误代号。现在只用 KONG、XINGBIE、SHUZI。private 表示别的类不能直接拿这个变量。

    public ShuruCuowu(String daihao) { // 【能改】创建错误时，把代号传进来。public 表示别的类可以调用。
        super(daihao); // 【不能改】super 是 Java 规定的，把代号交给 Exception 自己保存一份。
        this.daihao = daihao; // 【不能改】this.daihao 表示“这个对象自己的 daihao”。等号右边是传进来的那个。
    }

    public String quDaihao() { // 【能改】方法名 quDaihao 是我们起的，意思是“取代号”。
        return daihao; // 【不能改】return 把代号交回给调用它的人。
    }
}
