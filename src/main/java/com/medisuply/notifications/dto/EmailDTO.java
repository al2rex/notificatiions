package com.medisuply.notifications.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailDTO {

    private String to;

    private String subject;

    private String content;

    private String phone;

    private String contentPhone;


}
