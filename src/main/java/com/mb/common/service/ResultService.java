package com.mb.common.service;

import com.mb.common.dto.OrderResponseDTO;
import com.mb.common.dto.ResultSubmitRequestDTO;

public interface ResultService {

    OrderResponseDTO submitResults(Long orderId,
                                           ResultSubmitRequestDTO request) ;
 
    
}