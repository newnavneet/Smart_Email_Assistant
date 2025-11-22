package com.email.writer;

import lombok.Data;

//Pojo ClassD
@Data
public class Request {
    private String emailContent;
    private String tone;

    public String getEmailContent() {
        return emailContent;
    }

    public Request(String emailContent, String tone) {
        this.emailContent = emailContent;
        this.tone = tone;
    }

    public String getTone() {
        return tone;
    }


}
