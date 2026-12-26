package com.alexander.backend.repository;

import com.alexander.backend.model.WorkOrder;
import java.util.List;

public interface WorkOrderRepository {

    void addWorkOrder(WorkOrder wo);

    List<WorkOrder> getAllWorkOrders();

    WorkOrder searchWorkOrder(String idWo);

    void updateStatusProgress(String idWo, String statusBaru);

    void deleteWorkOrder(String idWo);
}
