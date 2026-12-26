/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  ADVAN
 * Created: 26 Dec 2026
 */

CREATE TABLE IF NOT EXISTS work_orders (
    id_wo VARCHAR(50) PRIMARY KEY,
    nama_pelanggan VARCHAR(100) NOT NULL,
    nama_barang VARCHAR(100) NOT NULL,
    biaya DOUBLE NOT NULL,
    status_progres VARCHAR(50) NOT NULL,
    kode_qr VARCHAR(100)
);