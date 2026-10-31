package com.example.tailorShop.controller;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tailorShop.domain.OrderStatus;
import com.example.tailorShop.service.AlterationService;
import com.example.tailorShop.service.CustomerService;
import com.example.tailorShop.service.TailorService;
import com.example.tailorShop.service.TailoringOrderService;
import com.example.tailorShop.service.WorkstationService;

@RestController 
@RequestMapping 
public class DashboardController {

    @Autowired 
    private CustomerService customerServ;

    @Autowired 
    private TailorService tailorServ;

    @Autowired 
    private WorkstationService workstationServ;

    @Autowired 
    private TailoringOrderService tailoringOrderService;

    @Autowired 
    private AlterationService alterationServ;

    @GetMapping ("/summary")
    public Map<String, Long> summary(){
        Map<String, Long> result = new LinkedHashMap<>();

        result.put("customers", customerServ.count());
        result.put("tailors", tailorServ.count());
        result.put("freeWorkstations", (long) workstationServ.findFreeWorkstations().size());
        result.put("ordersToday", tailoringOrderService.countByOrderDate(LocalDate.now()));
        result.put("placed",
                tailoringOrderService.countByStatus(OrderStatus.PLACED));
        result.put("alterations", alterationServ.count());

        return result;

    }
}
