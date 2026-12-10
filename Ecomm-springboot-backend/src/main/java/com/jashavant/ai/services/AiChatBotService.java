package com.jashavant.ai.services;

import com.jashavant.exception.ProductException;
import com.jashavant.response.ApiResponse;

public interface AiChatBotService {

    ApiResponse aiChatBot(String prompt,Long productId,Long userId) throws ProductException;
}
