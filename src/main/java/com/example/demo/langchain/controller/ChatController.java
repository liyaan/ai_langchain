package com.example.demo.langchain.controller;


import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;

@RestController
@RequestMapping("/ai/chat")
@CrossOrigin
@RequiredArgsConstructor
public class ChatController {

    @Resource(name = "")
    private OpenAiStreamingChatModel streamingChatModel;
    @RequestMapping("")
    public String chat(String message) {
        System.out.println("chat:"+message);
        String response;
        if (message.contains("您好") || message.contains("hello") || message.contains("hi")){
            response = "您好!我是AI助手,很高兴为您服务";
        }else if (message.contains("天气") || message.contains("weather")){
            response = "您好!我是AI助手,很高兴为您服务,您是要查询今天的天气吗";
        }else if (message.contains("时间") || message.contains("time")){
            response = "您好!我是AI助手,很高兴为您服务,当前时间是:"+java.time.LocalDateTime.now().toString();
        }else if (message.contains("帮助") || message.contains("help")){
            response = "您好!我是AI助手,很高兴为您服务,我可以帮您查时间 天气 等问题";
        }else{
            response = "我接收到您的消息:\""+message+"\",在完整版本中，我会使用AI模型来理解和回应你的消息";
        }
        System.out.println("chat result:"+response);
        return response;
    }

    @RequestMapping(value = "/chatstream")
    public Flux<String> chatstream(@RequestParam("message") String message)
    {
        String response;
        if (message.contains("您好") || message.contains("hello") || message.contains("hi")){
            response = "您好!我是AI助手,很高兴为您服务";
        }else if (message.contains("天气") || message.contains("weather")){
            response = "您好!我是AI助手,很高兴为您服务,您是要查询今天的天气吗";
        }else if (message.contains("时间") || message.contains("time")){
            response = "您好!我是AI助手,很高兴为您服务,当前时间是:"+java.time.LocalDateTime.now().toString();
        }else if (message.contains("帮助") || message.contains("help")){
            response = "您好!我是AI助手,很高兴为您服务,我可以帮您查时间 天气 等问题";
        }else{
            response = "我接收到您的消息:\""+message+"\",在完整版本中，我会使用AI模型来理解和回应你的消息";
        }
        String[] characters = message.split(",");
        return Flux.interval(Duration.ofMillis(200)).take(
                characters.length
        ).map(index->{
            String c = characters[index.intValue()];
            if (index.intValue() == characters.length - 1){
                System.out.println();
            }
            return "data "+c + "\n\n";
        });
//        return Flux.create(emitter -> {
//            streamingChatModel.chat(response, new StreamingChatResponseHandler()
//            {
//                @Override
//                public void onPartialResponse(String partialResponse)
//                {
//                    emitter.next(partialResponse);
//                }
//
//                @Override
//                public void onCompleteResponse(ChatResponse chatResponse) {
//                    emitter.complete();
//                }
//                @Override
//                public void onError(Throwable throwable)
//                {
//                    emitter.error(throwable);
//                }
//            });
//        });
    }
}
