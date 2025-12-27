package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.CustomerReturn;

public interface CustomerReturnService {
    CustomerReturn add(CustomerReturn customerReturn);
    List<CustomerReturn> getAll();
    CustomerReturn getById(int id);
}
