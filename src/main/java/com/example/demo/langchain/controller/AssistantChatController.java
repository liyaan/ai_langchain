package com.example.demo.langchain.controller;

import com.example.demo.langchain.CalculatorTool;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai/assistant")
@CrossOrigin
@RequiredArgsConstructor
public class AssistantChatController {
    @Autowired
    private CalculatorTool calculatorTool;

    @GetMapping("testTool")
    public String testTool(
            @RequestParam("operation") String operation,
            @RequestParam(value = "a",required = false) Integer a,
            @RequestParam(value = "b",required = false) Integer b,
            @RequestParam(value = "s",required = false) String s
    ){
        System.out.println("testTool operation:"+operation);
        try {
            switch (operation.toLowerCase()){
                case "add":
                    if (a == null || b == null){
                        return "Error: Parameters are null";
                    }
                    int sum = calculatorTool.add(a,b);
                    return String.format("add %d + %d = %d", a,b,sum);
                case "subtract":
                    if (a == null || b == null){
                        return "Error: Parameters are null";
                    }
                    int subtract = calculatorTool.subtract(a,b);
                    return String.format("subtract %d + %d = %d", a,b,subtract);
                case "multiply":
                    if (a == null || b == null){
                        return "Error: Parameters are null";
                    }
                    int multiply = calculatorTool.multiply(a,b);
                    return String.format("subtract %d + %d = %d", a,b,multiply);
                case "stringLength":
                    if (s == null){
                        return "Error: Parameters are null";
                    }
                    int stringLength = calculatorTool.stringLength(s);
                    return String.format("subtract %s  = %d", s,stringLength);
                case "sqrt":
                    if (a == null){
                        return "Error: Parameters are null";
                    }
                    double sqrt = calculatorTool.sqrt(a);
                    return String.format("subtract %d  = %.2f", a,sqrt);
                case "isEven":
                    if (a == null){
                        return "Error: Parameters are null";
                    }
                    boolean isEven = calculatorTool.isEven(a);
                    return String.format("isEven %d = %s", a,isEven);

                case "max":
                    if (a == null || b == null){
                        return "Error: Parameters are null";
                    }
                    int max = calculatorTool.max(a,b);
                    return String.format("max %d %d = %d", a,b,max);

                case "min":
                    if (a == null || b == null){
                        return "Error: Parameters are null";
                    }
                    int min = calculatorTool.min(a,b);
                    return String.format("min %d %d = %d", a,b,min);
                default:
                    return "Error: Unknown operation";
            }
        }catch (Exception e){
            return "Error: "+e.getMessage();
        }
    }
    @GetMapping("/chat")
    public String assistantChat(@RequestParam("message") String message){
        System.out.println("assistantChat operation:"+message);
        String response;
        if (message.contains("计算") || message.contains("calculate")){
            if (message.contains("+") || message.contains("加")){
                response = "检测到加法计算请求。请使用api/assistant/testTool?operation=add&a=数字1&b=数字2 进行具体计算";
            }else if (message.contains("长度") || message.contains("length")){
                response = "检测到字符串长度计算请求。请使用api/assistant/testTool?operation=stringLength&s=字符串 进行具体计算";
            }else if (message.contains("平方根") || message.contains("sqrt")){
                response = "检测到平方根计算请求。请使用api/assistant/testTool?operation=sqrt&a=数字 进行具体计算";
            }else{
                response = "检测到计算请求。请使用加法(add) 减法(subtract) 进行具体计算";
            }
        }else{
            response = "我接收到您的消息:\""+message+"\",在完整版本中，我会使用AI模型来理解和回应你的消息";
        }
        System.out.println("assistantChat response:"+response);
        return response;
    }
}
