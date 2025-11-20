package com.supnum.server_management.repository;

import com.supnum.server_management.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {

    boolean existsByIpAddress(String ipAddress);
}