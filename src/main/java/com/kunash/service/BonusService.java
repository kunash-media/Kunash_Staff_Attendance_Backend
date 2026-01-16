package com.kunash.service;


import com.kunash.dto.request.BonusRequest;

public interface BonusService {
    void addBonus(Long staffId, BonusRequest request);
}
