package com.kunash.service;


import com.kunash.dto.request.AdvanceRequest;

public interface AdvanceService {

    void addAdvance(Long staffId, AdvanceRequest request);
}
