package com.example.ImplementingREST.Example2.Service;

import com.example.ImplementingREST.Example2.Model.PaymentDetails;
import com.example.ImplementingREST.Example2.NotEnoughMoneyException;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentDetails proceesPayment(){
        throw new NotEnoughMoneyException();
    }
}
