package com.example.demo.langchain;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTool {

    @Tool("计算字符串的长度")
    public int stringLength(String s) {
        System.out.println("Called stringLength with s='" + s + "'");
        return s.length();
    }

    @Tool("计算两个整数的和")
    public int add(int a, int b) {
        System.out.println("Called add with a=" + a + ", b=" + b);
        return a + b;
    }

    @Tool("计算整数的平方根")
    public double sqrt(int x) {
        System.out.println("Called sqrt with x=" + x);
        return Math.sqrt(x);
    }

    @Tool("计算整数的乘积")
    public int multiply(int a,int b) {
        System.out.println("Called multiply with a=" + a+" , b="+b);
        int product = a*b;
        System.out.println("Called multiply Result product=" + product);
        return product;
    }

    @Tool("计算两个整数的差")
    public int subtract(int a,int b) {
        System.out.println("Called subtract with a=" + a+" , b="+b);
        int product = a-b;
        System.out.println("Called subtract Result product=" + product);
        return product;
    }

    @Tool("判断一个整数是否为偶数")
    public boolean isEven(int a) {
        System.out.println("Called isEven with a=" + a);
        boolean even = a % 2 == 0;
        System.out.println("Called isEven Result even=" + even);
        return even;
    }

    @Tool("获取两个整数中的较大值。输入两个整数，返回较大的那个数")
    public int max(int a,int b) {
        System.out.println("Called max with a=" + a+",b=" + b);
        int result = max(a,b);
        System.out.println("Called isEven Result even=" + result);
        return result;
    }

    @Tool("获取两个整数中的较小值。输入两个整数，返回较小的那个数")
    public int min(int a,int b) {
        System.out.println("Called max with a=" + a+",b=" + b);
        int result = min(a,b);
        System.out.println("Called isEven Result even=" + result);
        return result;
    }
}
