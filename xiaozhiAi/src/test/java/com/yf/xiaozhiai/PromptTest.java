package com.yf.xiaozhiai;

import com.yf.xiaozhiai.assistant.Assistant;
import com.yf.xiaozhiai.assistant.SeparateChatAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PromptTest {
    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void test1(){
        System.out.println(separateChatAssistant.chat(1,"我是谁？"));
    }

    @Autowired
    private Assistant assistant;

    @Test
    public void test2(){
        System.out.println(assistant.chat("我是yf"));
        System.out.println(assistant.chat("你是谁？"));
        System.out.println(assistant.chat("我是谁？"));
    }

    @Test
    public void test3(){
        System.out.println(assistant.chat2("v1","知道其它神兽吗？"));
    }

    @Test
    public void test4(){
        System.out.println(separateChatAssistant.chat3(8,"知道物理界的几大神兽吗？","yf",24));
    }
}
