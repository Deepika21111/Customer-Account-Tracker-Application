package com.cat.service;

import com.cat.dto.CustomerCreateRequest;
import com.cat.dto.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerCreateRequest request);
    CustomerResponse getCustomerById(Long customerId);
    List<CustomerResponse> getAllCustomers();
    void deleteCustomer(Long customerId);
}
