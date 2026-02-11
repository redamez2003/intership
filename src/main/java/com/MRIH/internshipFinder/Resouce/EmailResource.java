package com.MRIH.internshipFinder.Resouce;

import com.MRIH.internshipFinder.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailResource {
    @Autowired
    private EmailService emailService;


}
