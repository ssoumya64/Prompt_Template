package com.prompt_template.service;

import com.prompt_template.model.CourseEnquiry;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Service
public class EnquiryService {
    private final ChatClient chatClient;
    @Value("classpath:/Prompts/courseEnquirytemplate.st")
    Resource enquiryTemplate;

    public EnquiryService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    public String processEnquiry(CourseEnquiry courseEnquiry){

        return chatClient
                .prompt()
                .user(promptUserSpec ->
                        promptUserSpec.text(enquiryTemplate)
                                .param("studentName",courseEnquiry.name())
                                .param("studentEmail",courseEnquiry.email())
                                .param("enquireMessage",courseEnquiry.question())
                )
                .call()
                .content();
    }
}
