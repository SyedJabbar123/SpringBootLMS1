
package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportStop;


public interface transportStopRepository extends JpaRepository<TransportStop, Long> {

    // Retrieves all transport stops that are currently marked as active ('Y')
    @Query(value = "select * from TBLTRANSPORTSTOP  where ISACTIVE='Y'", nativeQuery = true)
    public List<TransportStop> findActive();
	
    // Fetches a specific transport stop record by its primary ID
    @Query(value = "select * from TBLTRANSPORTSTOP where TRANSPORTSTOP_ID = :id", nativeQuery = true)
    public TransportStop findOne(@Param("id") Long id);
	
//    // Searches for active stops where the name matches a specific keyword (e.g., "Terminal" or "Station")
//    @Query(value = "SELECT * FROM TBLTRANSPORTSTOP "
//            + "WHERE (TRANSPORTSTOP_NAME LIKE %?1%) "
//            + "AND ISACTIVE='Y'", nativeQuery = true)
//    List<TransportStop> findBySearch(String search);

    /**
     * Filters active transport stops based on their broader Location/City ID.
     * Logic: If :LOC_ID is 0, it returns all active stops regardless of location.
     * If :LOC_ID > 0, it filters specifically for stops within that location.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTSTOP "
            + "WHERE (LOCATION_ID = CASE WHEN :LOC_ID = 0 THEN LOCATION_ID ELSE :LOC_ID END OR LOCATION_ID IS NULL) "
            + "AND ISACTIVE='Y'", nativeQuery = true)
    List<TransportStop> findByAdvancedSearch(
            @Param("LOC_ID") Long locationId);

    /**
     * Filters all transport stops (Active & Inactive) by Location ID.
     * Useful for administrative views or historical location mapping.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTSTOP "
            + "WHERE (LOCATION_ID = CASE WHEN :LOC_ID = 0 THEN LOCATION_ID ELSE :LOC_ID END OR LOCATION_ID IS NULL)", nativeQuery = true)
    List<TransportStop> findAllByAdvancedSearch(
            @Param("LOC_ID") Long locationId);
}