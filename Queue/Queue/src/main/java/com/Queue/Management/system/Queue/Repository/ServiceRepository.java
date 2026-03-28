package com.Queue.Management.system.Queue.Repository;

import com.Queue.Management.system.Queue.Entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
}