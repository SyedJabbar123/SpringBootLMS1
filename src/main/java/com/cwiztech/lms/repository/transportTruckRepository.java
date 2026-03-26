
package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportTruck;
public interface transportTruckRepository extends JpaRepository<TransportTruck, Long> {
	@Query(value = "select * from TBLTRANSPORTTRUCK   where ISACTIVE='Y'", nativeQuery = true)
	public List<TransportTruck> findActive();
	
	@Query(value = "select * from TBLTRANSPORTTRUCK where TRANSPORTTRUCK_ID = :id", nativeQuery = true)
   public TransportTruck findOne(@Param("id") Long id);
}
