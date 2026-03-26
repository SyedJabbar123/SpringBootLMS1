package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportRoute;
public interface transportRouteRepository extends JpaRepository<TransportRoute, Long> {
	@Query(value = "select * from TBLTRANSPORTROUTE where ISACTIVE='Y'", nativeQuery = true)
	public List<TransportRoute> findActive();
	
	@Query(value = "select * from TBLTRANSPORTROUTE where TRANSPORTROUTE_ID = :id", nativeQuery = true)
   public TransportRoute findOne(@Param("id") Long id);
}
