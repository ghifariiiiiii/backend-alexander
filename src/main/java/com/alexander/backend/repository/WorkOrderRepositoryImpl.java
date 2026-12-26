/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alexander.backend.repository;

import com.alexander.backend.model.WorkOrder;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class WorkOrderRepositoryImpl implements WorkOrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public WorkOrderRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<WorkOrder> rowMapper = (rs, rowNum) -> new WorkOrder(
            rs.getString("id_wo"),
            rs.getString("nama_pelanggan"),
            rs.getString("nama_barang"),
            rs.getDouble("biaya"),
            rs.getString("status_progres"),
            rs.getString("kode_qr")
    );

    @Override
    public void addWorkOrder(WorkOrder wo) {
        String sql = "INSERT INTO work_orders (id_wo, nama_pelanggan, nama_barang, biaya, status_progres, kode_qr) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                wo.getIdWo(),
                wo.getNamaPelanggan(),
                wo.getNamaBarang(),
                wo.getBiaya(),
                wo.getStatusProgres(),
                wo.getKodeQr()
        );
    }

    @Override
    public List<WorkOrder> getAllWorkOrders() {
        String sql = "SELECT * FROM work_orders";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public WorkOrder searchWorkOrder(String idWo) {
        String sql = "SELECT * FROM work_orders WHERE id_wo = ?";
        List<WorkOrder> results = jdbcTemplate.query(sql, rowMapper, idWo);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public void updateStatusProgress(String idWo, String statusBaru) {
        String sql = "UPDATE work_orders SET status_progres = ? WHERE id_wo = ?";
        jdbcTemplate.update(sql, statusBaru, idWo);
    }

    @Override
    public void deleteWorkOrder(String idWo) {
        String sql = "DELETE FROM work_orders WHERE id_wo = ?";
        jdbcTemplate.update(sql, idWo);
    }
}
