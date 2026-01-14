package com.yf.xiaozhiai.pojo;


public class ChatForm {
    private Long memoryId;//对话id
    private String message;//用户问题

    public ChatForm() {
    }

    public ChatForm(Long memoryId, String message) {
        this.memoryId = memoryId;
        this.message = message;
    }

    public Long getMemoryId() {
        return memoryId;
    }

    public void setMemoryId(Long memoryId) {
        this.memoryId = memoryId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "ChatForm{" +
                "memoryId=" + memoryId +
                ", message='" + message + '\'' +
                '}';
    }
}
