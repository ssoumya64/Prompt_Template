package com.prompt_template.controller;

import com.prompt_template.model.CourseEnquiry;
import com.prompt_template.service.EnquiryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class EnquiryController {

   private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    @GetMapping("/help")
    public String help(@RequestBody CourseEnquiry courseEnquiry){

      return enquiryService.processEnquiry(courseEnquiry);
    }
}
