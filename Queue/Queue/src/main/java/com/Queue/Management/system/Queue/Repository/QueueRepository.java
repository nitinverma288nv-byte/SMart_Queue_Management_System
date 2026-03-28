package com.Queue.Management.system.Queue.Repository;

import com.Queue.Management.system.Queue.Entity.QueueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QueueRepository extends JpaRepository<QueueEntity, Long> {

}