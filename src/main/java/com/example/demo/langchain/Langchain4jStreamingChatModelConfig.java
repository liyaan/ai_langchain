package com.example.demo.langchain;

import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

//创建流式聊天模型配置
@Configuration
public class Langchain4jStreamingChatModelConfig {
    @Value("${langchain4j.open-ai.chat-model.api-key}")
    private String apiKey;

    @Value("${langchain4j.open-ai.chat-model.base-url}")
    private String baseUrl;

    @Value("${langchain4j.open-ai.chat-model.model-name}")
    private String modelName;

    @Value("${langchain4j.open-ai.chat-model.log-requests}")
    private Boolean logRequests;

    @Value("${langchain4j.open-ai.chat-model.log-responses}")
    private Boolean logResponses;

    @Bean("langchain4jStreamingChatModel")
    public StreamingChatModel streamingChatModel() {
        Map<String,String> map = new HashMap<>();
        map.put("Content-Type","application/json");
        map.put("charset","utf-8");
        return OpenAiStreamingChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(modelName)        //使用的模型名称
                .temperature(0.7)           // 控制回答的随机性（0-1，越高越随机）
                .maxTokens(1000)           // 单次回答的最大token数
                .logRequests(logRequests)   // 记录请求日志
                .logResponses(logResponses) // 记录响应日志
                .returnThinking(true)       // 是否返回AI的思考过程
//                .customHeaders(map)
                .build();
    }
}







