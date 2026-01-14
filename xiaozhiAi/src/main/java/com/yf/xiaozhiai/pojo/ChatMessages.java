package com.yf.xiaozhiai.pojo;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("chat_messages")
public class ChatMessages {
    @Id //唯一标识，映射到mongodb中文档的_id字段
    private ObjectId id;

    private String memoryId;

    private  String content;// 存储当前聊天记录的json字符串

    public ChatMessages() {
    }

    public ChatMessages(String memoryId, String content) {
        this.memoryId = memoryId;
        this.content = content;
    }

    public ChatMessages(ObjectId id, String memoryId, String content) {
        this.id = id;
        this.memoryId = memoryId;
        this.content = content;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getMemoryId() {
        return memoryId;
    }

    public void setMemoryId(String memoryId) {
        this.memoryId = memoryId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "ChatMessages{" +
                "id=" + id +
                ", memoryId='" + memoryId + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
