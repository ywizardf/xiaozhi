package com.yf.xiaozhiai.config;

import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import dev.langchain4j.community.model.dashscope.QwenEmbeddingModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingModelConfig {
    @Bean
    public EmbeddingModel embeddingModel() {
        return QwenEmbeddingModel.builder()
                .apiKey("sk-71cfda76399140fa9e92b1a6c613387d")
                .modelName("text-embedding-v4")
                .dimension(1024)
                .build();
        }
}
