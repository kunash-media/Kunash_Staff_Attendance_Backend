package com.kunash.service;


import com.kunash.dto.request.SalarySlipRequest;
import com.kunash.dto.response.SalarySlipResponse;
import com.kunash.dto.response.SalarySlipResponseDTO;

import java.time.LocalDate;

public interface SalarySlipService {

    SalarySlipResponse generateSalarySlip(Long staffId, LocalDate month);

    SalarySlipResponse generateSlip(Long staffId, SalarySlipRequest request);

   SalarySlipResponseDTO generateSalarySlip(Long staffId, String month);

}
