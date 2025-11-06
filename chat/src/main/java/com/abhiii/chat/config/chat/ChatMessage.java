package com.abhiii.chat.config.chat;

import lombok.*;

import java.awt.*;
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ChatMessage {

    private String content;
    private String sender;
    private MessageType type;
}
