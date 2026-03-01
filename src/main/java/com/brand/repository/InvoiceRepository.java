package com.brand.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.brand.entity.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
}
