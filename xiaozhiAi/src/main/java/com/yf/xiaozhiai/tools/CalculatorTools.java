package com.yf.xiaozhiai.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import dev.langchain4j.service.MemoryId;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTools {
    @Tool(name = "sum",value = "将两个参数a和b相加并返回运算结果")
    double sum(
            @ToolMemoryId int memoryId,
            @P(value = "加数1", required = true) double a,
            @P(value = "加数2", required = true)double b) {
        System.out.println("调用加法运算+memoryId："+memoryId);
        return a + b;
    }
    @Tool
    double squareRoot(
            @ToolMemoryId int memoryId,
            double x) {
        System.out.println("调用平方根运算memoryId："+memoryId);
        return Math.sqrt(x);
    }
}
