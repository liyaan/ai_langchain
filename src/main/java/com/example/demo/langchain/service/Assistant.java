package com.example.demo.langchain.service;


public interface Assistant {
    String chat(String userMessage);
    String greet(String userMessage);
    String solveMath(String userMessage);
}

