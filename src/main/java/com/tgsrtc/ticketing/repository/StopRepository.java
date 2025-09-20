package com.tgsrtc.ticketing.repository;

import com.tgsrtc.ticketing.entity.Stop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StopRepository extends JpaRepository<Stop, Long> {
    List<Stop> findByRouteIdOrderByStopOrderAsc(Long routeId);
}
