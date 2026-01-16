package com.kunash.service;


import com.kunash.dto.request.StaffCreateRequest;
import com.kunash.dto.response.StaffResponse;

import java.util.List;

public interface StaffService {
    boolean staffExists(Long staffId);
    StaffResponse createStaff(StaffCreateRequest request);
    StaffResponse updateStaff(Long id, StaffCreateRequest request);
    void deleteStaff(Long staffId);
    void deleteStaffWithDependencies(Long staffId);
    List<StaffResponse> getAllStaff(String search, String role, String status);
    StaffResponse getStaffById(Long staffId);
}