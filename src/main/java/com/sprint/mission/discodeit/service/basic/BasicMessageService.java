package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.repository.MessageRepository;
import com.sprint.mission.discodeit.service.MessageService;

import java.util.List;
import java.util.UUID;

public class BasicMessageService implements MessageService {
    private final MessageRepository messageRepository;

    public BasicMessageService(MessageRepository messageRepository){
        this.messageRepository = messageRepository;
    }

    @Override
    public Message create(UUID messageId, UUID authorId, String content){
        Message message = new Message(messageId, authorId, content);
        return messageRepository.save(message);
    }

    @Override
    public Message find(UUID messageId){
        return messageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("메시지를 찾을 수 없습니다. id=" + messageId));
    }

    @Override
    public List<Message> findAll(){
        return messageRepository.findAll();
    }

    @Override
    public Message update(UUID messageId, String content){
        Message message = find(messageId);
        message.update(content);
        return messageRepository.save(message);
    }

    @Override
    public void delete(UUID messageId){
        if (!messageRepository.existsById(messageId)){
            throw new IllegalArgumentException("메시지를 찾을 수 없습니다. id=" + messageId);
        }
        messageRepository.deleteById(messageId);
    }
}
