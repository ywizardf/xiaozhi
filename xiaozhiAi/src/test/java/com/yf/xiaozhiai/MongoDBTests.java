package com.yf.xiaozhiai;

import com.yf.xiaozhiai.pojo.ChatMessages;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

@SpringBootTest
public class MongoDBTests {
    @Autowired
    private MongoTemplate mongoTemplate;

    /*
    * 插入文档
    * */
//    @Test
//    public void testInsert() {
//        mongoTemplate.insert(new ChatMessages("1L","聊天记录"));
//    }

    @Test
    public void testInsert2() {
        mongoTemplate.insert(new ChatMessages(null,"聊天记录"));
    }

    @Test
    public void testFind() {
        ChatMessages chatMessages = mongoTemplate.findById("696244ef60e40cf0205b9a0a", ChatMessages.class);
        System.out.println(chatMessages);
    }

    @Test
    public void testUpdate() {
        Criteria criteria = Criteria.where("id").is("696244ef60e40cf0205b9a0a");
        Query query = new Query(criteria);
        Update update = new Update();
        update.set("content", "更新后的内容");
        //查询->更新
        mongoTemplate.updateFirst(query, update, ChatMessages.class);
    }

    @Test
    public void testDelete() {
        Criteria criteria = Criteria.where("id").is("696244ef60e40cf0205b9a0a");
        Query query = new Query(criteria);
        mongoTemplate.remove(query, ChatMessages.class);
    }
}
