/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alexander.backend.controller;

import com.alexander.backend.model.WorkOrder;
import com.alexander.backend.service.WorkOrderService;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/work-orders")
public class WorkOrderController {

    private final WorkOrderService service;

    public WorkOrderController(WorkOrderService service) {
        this.service = service;
    }

    // GET semua data: http://localhost:8080/api/work-orders
    @GetMapping
    public List<WorkOrder> getAll() {
        return service.getAllWorkOrders();
    }

    // GET cari 1 data: http://localhost:8080/api/work-orders/WO001
    @GetMapping("/{idWo}")
    public ResponseEntity<WorkOrder> getById(@PathVariable String idWo) {
        WorkOrder wo = service.searchWorkOrder(idWo);
        if (wo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(wo);
    }

    // POST tambah data: http://localhost:8080/api/work-orders
    @PostMapping
    public ResponseEntity<String> create(@RequestBody WorkOrder wo) {
        service.addWorkOrder(wo);
        return ResponseEntity.ok("Work Order berhasil ditambahkan");
    }

    // PUT update status: http://localhost:8080/api/work-orders/WO001/status
    @PutMapping("/{idWo}/status")
    public ResponseEntity<String> updateStatus(
            @PathVariable String idWo,
            @RequestBody Map<String, String> body) {
        String statusBaru = body.get("statusProgres");
        service.updateStatusProgress(idWo, statusBaru);
        return ResponseEntity.ok("Status Work Order berhasil diupdate");
    }

    // DELETE hapus data: http://localhost:8080/api/work-orders/WO001
    @DeleteMapping("/{idWo}")
    public ResponseEntity<String> delete(@PathVariable String idWo) {
        service.deleteWorkOrder(idWo);
        return ResponseEntity.ok("Work Order berhasil dihapus");
    }
}
