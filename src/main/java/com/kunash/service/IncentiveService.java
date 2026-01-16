
package com.kunash.service;


import com.kunash.dto.request.IncentiveRequest;
import org.springframework.stereotype.Service;

@Service
public interface IncentiveService {
    void addIncentive(Long staffId, IncentiveRequest request);
}