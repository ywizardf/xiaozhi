package com.yf.xiaozhiai.config;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatModelConfig {
    //消息发送模型配置
    @Bean
    public ChatModel chatModel() {
        return  OpenAiChatModel.builder()
                .baseUrl("https://api.deepseek.com/v1")//OpenAiChatModel的baseUrl只需要填基础根地址（https://api.deepseek.com/v1），内置会自动拼接/chat/completions；
                .apiKey("sk-a6446a01ec9c47778b1a6856d07af2ba") //设置模型apiKey
                .modelName("deepseek-chat") //设置模型名称
                .logRequests(true)
                .logResponses(true)
                .build();
    }


    @Bean
    public OpenAiStreamingChatModel streamingChatModel() {
        // 核心：使用 LangChain4j 的 OpenAiStreamingChatModelBuilder（专属构建器）
        return new OpenAiStreamingChatModel.OpenAiStreamingChatModelBuilder()
                // 配置 DeepSeek API Key
                .apiKey("sk-a6446a01ec9c47778b1a6856d07af2ba")
                // 配置 DeepSeek 基础地址（兼容 OpenAI 接口）
                .baseUrl("https://api.deepseek.com/v1")
                // 配置模型名称
                .modelName("deepseek-chat")
                // 可选配置：开启日志（对应 LangChain4j 日志）
                .logRequests(true)
                .logResponses(true)
                // 构建流式模型（无需额外调用 streaming()，该构建器本身就是流式模型专用）
                .build();
    }
}
