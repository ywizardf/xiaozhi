package com.yf.xiaozhiai.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(wiringMode = EXPLICIT, chatModel = "chatModel",chatMemory = "chatMemory")
public interface Assistant {
//    @UserMessage("你是我的好朋友，请用上海话回答问题，并且添加一些表情符号。 {{it}}") //{{it}}表示这里唯一的参数的占位符
    @UserMessage("你是我的好朋友，请用上海话回答问题，并且添加一些表情符号。 {{message}}")
    String chat(@V("message") String userMessage);

    //当两者（hatMemory：直接指定一个具体的聊天记忆实例对象，
    // hatMemoryProvider：指定一个聊天记忆提供者，用于动态创建不同的聊天记忆实例）
    // 同时设置时，chatMemoryProvider 优先级更高
    // 这里使用了chatMemoryProvider(上面也是，直接默认使用了chatMemoryProvider)
    @UserMessage("你是我的好朋友，请用东北话回答问题，并且添加一些表情符号。 {{message}}")
    String chat2(@MemoryId String memoryId, @V("message") String userMessage);
}
