package com.qsp.Smart_Bus_Pass.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qsp.Smart_Bus_Pass.entity.BusPass;

@Repository
public interface BusPassRepository extends JpaRepository<BusPass, Long> {

	BusPass save(BusPass pass);

}
