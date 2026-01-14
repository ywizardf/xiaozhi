package com.yf.xiaozhiai;

import com.yf.xiaozhiai.assistant.Assistant;
import com.yf.xiaozhiai.assistant.SeparateChatAssistant;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class XiaozhiAiApplicationTests {

    @Test
    void contextLoads() {
        //初始化模型
        OpenAiChatModel model = OpenAiChatModel.builder()
        .baseUrl("https://api.deepseek.com/v1")//OpenAiChatModel的baseUrl只需要填基础根地址（https://api.deepseek.com/v1），内置会自动拼接/chat/completions；
        .apiKey("sk-a6446a01ec9c47778b1a6856d07af2ba") //设置模型apiKey
        .modelName("deepseek-reasoner") //设置模型名称
        .build();

        //向模型提问
        String answer = model.chat("你好");
        //输出结果
        System.out.println("模型返回结果："+answer);
    }

    @Autowired
    @Qualifier("chatModel")
    private ChatModel model;

    @Test
    void contextLoads2() {
        String answer = model.chat("你是谁？");
        System.out.println("模型返回结果："+answer);
    }


    @Test
    void contextLoads3() {
        Assistant assistant = AiServices.create(Assistant.class, model);
        String answer = assistant.chat("你是谁？");
        System.out.println("模型返回结果："+answer);
    }

    @Autowired
    private Assistant assistant;

    @Test
    void test4(){
        assistant.chat("你是谁？多大了(今天是2026年1月10日)？");
    }

    @Test
    public void test5(){
        MessageWindowChatMemory memory = MessageWindowChatMemory.withMaxMessages(10);
        Assistant assistant1 = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(memory)
                .build();

        assistant1.chat("我是yf，你好！");
        assistant1.chat("我是谁？");
    }

    @Test
    public void test6(){
        assistant.chat("我是李白，你好！");
        assistant.chat("我是谁？");
    }

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void test7(){
        String answer1 = separateChatAssistant.chat(1,"我是yf，你好！");
        String answer2 = separateChatAssistant.chat(1,"我是谁？");

        String answer3 = separateChatAssistant.chat(2,"我是李白，你好！");
        String answer4 = separateChatAssistant.chat(2,"我是谁？");
    }
}
