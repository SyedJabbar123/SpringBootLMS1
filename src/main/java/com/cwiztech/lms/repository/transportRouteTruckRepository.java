package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportRouteTruck;
public interface transportRouteTruckRepository extends JpaRepository<TransportRouteTruck, Long> {
	@Query(value = "select * from TBLTRANSPORTROUTETRUCK  where ISACTIVE='Y'", nativeQuery = true)
	public List<TransportRouteTruck> findActive();
	
	@Query(value = "select * from TBLTRANSPORTROUTETRUCK where TRANSPORTROUTETRUCK_ID = :id", nativeQuery = true)
   public TransportRouteTruck findOne(@Param("id") Long id);
}

