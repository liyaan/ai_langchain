package com.example.demo.controller;


public interface DeepSeekService {
    /**
     * 文本模型
     *
     * @param message 消息内容
     * @return AI答案
     */
    String completion(String message);

    String completionImage(String message);
    String completionMusic(String message);
    //public AjaxResult uploadFile(MultipartFile multipartFile, String purpose);

    String chatLangChain(String userMessage);
}
