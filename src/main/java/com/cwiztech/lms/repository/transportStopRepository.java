
package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportStop;
public interface transportStopRepository extends JpaRepository<TransportStop, Long> {
	@Query(value = "select * from TBLTRANSPORTSTOP  where ISACTIVE='Y'", nativeQuery = true)
	public List<TransportStop> findActive();
	
	@Query(value = "select * from TBLTRANSPORTSTOP where TRANSPORTSTOP_ID = :id", nativeQuery = true)
   public TransportStop findOne(@Param("id") Long id);
}
