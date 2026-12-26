/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alexander.backend.service;

import com.alexander.backend.model.WorkOrder;
import com.alexander.backend.repository.WorkOrderRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WorkOrderService {

    private final WorkOrderRepository repository;

    public WorkOrderService(WorkOrderRepository repository) {
        this.repository = repository;
    }

    public void addWorkOrder(WorkOrder wo) {
        repository.addWorkOrder(wo);
    }

    public List<WorkOrder> getAllWorkOrders() {
        return repository.getAllWorkOrders();
    }

    public WorkOrder searchWorkOrder(String idWo) {
        return repository.searchWorkOrder(idWo);
    }

    public void updateStatusProgress(String idWo, String statusBaru) {
        repository.updateStatusProgress(idWo, statusBaru);
    }

    public void deleteWorkOrder(String idWo) {
        repository.deleteWorkOrder(idWo);
    }
}
