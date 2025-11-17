package com.kilka.aipage.service;

import lombok.AllArgsConstructor;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class ServiceAi {
    private OpenAiChatModel openAiChatModel;

    public String generate(String topic){
        String textRequest = "Пришли мне 10 ссылок на источники по этой теме: " + topic;
        return openAiChatModel.call(textRequest);
    }
}
