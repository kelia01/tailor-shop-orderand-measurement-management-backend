
package com.example.tailorShop.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tailorShop.domain.OrderStatus;

@Service
public class DashboardService {

    @Autowired
    private CustomerService customerServ;

    @Autowired
    private TailorService tailorServ;

    @Autowired
    private WorkstationService workstationServ;

    @Autowired
    private TailoringOrderService tailoringOrderServ;

    @Autowired
    private AlterationService alterationServ;

    public Map<String, Long> getSummary() {

        Map<String, Long> result = new LinkedHashMap<>();

        result.put("customers", customerServ.count());

        result.put("tailors", tailorServ.count());

        result.put("freeWorkstations",
                (long) workstationServ.findFreeWorkstations().size());

        result.put("ordersToday",
                tailoringOrderServ.countByOrderDate(LocalDate.now()));

        result.put("placed",
                tailoringOrderServ.countByStatus(OrderStatus.PLACED));

        result.put("alterations", alterationServ.count());

        return result;
    }
}
