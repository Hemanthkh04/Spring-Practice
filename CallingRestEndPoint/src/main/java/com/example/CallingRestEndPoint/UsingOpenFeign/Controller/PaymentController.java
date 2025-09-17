package com.example.CallingRestEndPoint.UsingOpenFeign.Controller;

import com.example.CallingRestEndPoint.UsingOpenFeign.Model.Payment;
import com.example.CallingRestEndPoint.UsingOpenFeign.proxy.PaymentsProxy;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

//@RestController
public class PaymentController {

   // private static Logger logger = Logger.getLogger(PaymentController.class.getName());

    private final PaymentsProxy paymentsProxy;

    public PaymentController(PaymentsProxy paymentsProxy){
        this.paymentsProxy = paymentsProxy;
    }

    @PostMapping("/payment")
    public Payment createPayment(
            @RequestBody Payment payment
    ){
        //logger.info("Received request with ID " + requestId + " ;Payment Amount: " + payment.getAmount());

        String requestId = UUID.randomUUID().toString();

//        return ResponseEntity
//                .status(HttpStatus.OK)
//                .header("requestId",requestId)
//                .body(payment);

        return paymentsProxy.createPayment(requestId,payment);
    }
}
