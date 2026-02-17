package com.cat.service;

import com.cat.dto.TransferRequest;
import com.cat.dto.TransferResponse;

public interface TransferService {
    TransferResponse transferFunds(TransferRequest request);
}
