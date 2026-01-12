package com.mmobile.pos.repo;

import com.mmobile.pos.model.SupplierModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepo extends JpaRepository<SupplierModel,Long> {
}
