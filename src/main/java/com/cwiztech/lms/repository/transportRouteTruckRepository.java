package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportRouteTruck;


public interface transportRouteTruckRepository extends JpaRepository<TransportRouteTruck, Long> {

    // Retrieves all active truck-to-route assignments
    @Query(value = "select * from TBLTRANSPORTROUTETRUCK  where ISACTIVE='Y'", nativeQuery = true)
    public List<TransportRouteTruck> findActive();
	
    // Fetches a specific truck assignment record by its primary ID
    @Query(value = "select * from TBLTRANSPORTROUTETRUCK where TRANSPORTROUTETRUCK_ID = :id", nativeQuery = true)
    public TransportRouteTruck findOne(@Param("id") Long id);
	
    /**
     * Advanced Search for active truck assignments with multi-parameter filtering.
     * Logic breakdown:
     * - ROUTE_ID = 0: Shows all routes.
     * - TRUCK_ID = 0: Uses 1=1 to bypass the single truck filter and check the list (:TRUCK_IDS) instead.
     * - DATE_FLAG = 0: Ignores the date range entirely.
     * - DATE_FLAG = 1: Restricts results between DATE_FROM and DATE_TO.
     */
	@Query(value = "SELECT * FROM TBLTRANSPORTROUTETRUCK "
            + "WHERE (TRANSPORTROUTE_ID = CASE WHEN :ROUTE_ID = 0 THEN TRANSPORTROUTE_ID ELSE :ROUTE_ID END OR TRANSPORTROUTE_ID IS NULL) "
            + "AND (CASE WHEN :TRUCK_ID = 0 THEN 1=1 ELSE TRANSPORTTRUCK_ID IN (:TRUCK_IDS) END OR TRANSPORTTRUCK_ID IS NULL) "
            + "AND (TRANSPORTROUTETRUCK_DATE >= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTETRUCK_DATE ELSE :DATE_FROM END OR TRANSPORTROUTETRUCK_DATE IS NULL) "
            + "AND (TRANSPORTROUTETRUCK_DATE <= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTETRUCK_DATE ELSE :DATE_TO END OR TRANSPORTROUTETRUCK_DATE IS NULL) "
            + "AND ISACTIVE='Y'", nativeQuery = true)
    List<TransportRouteTruck> findByAdvancedSearch(
            @Param("ROUTE_ID") Long routeId, 
            @Param("TRUCK_ID") Long truckId, 
            @Param("TRUCK_IDS") List<Long> truckIds,
            @Param("DATE_FLAG") Long dateFlag, 
            @Param("DATE_FROM") String dateFrom, 
            @Param("DATE_TO") String dateTo);

    /**
     * Advanced Search for all truck assignments, including historical or inactive records.
     * Follows the same logic as above but ignores the ISACTIVE='Y' constraint.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTROUTETRUCK "
            + "WHERE (TRANSPORTROUTE_ID = CASE WHEN :ROUTE_ID = 0 THEN TRANSPORTROUTE_ID ELSE :ROUTE_ID END OR TRANSPORTROUTE_ID IS NULL) "
            + "AND (CASE WHEN :TRUCK_ID = 0 THEN 1=1 ELSE TRANSPORTTRUCK_ID IN (:TRUCK_IDS) END OR TRANSPORTTRUCK_ID IS NULL) "
            + "AND (TRANSPORTROUTETRUCK_DATE >= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTETRUCK_DATE ELSE :DATE_FROM END OR TRANSPORTROUTETRUCK_DATE IS NULL) "
            + "AND (TRANSPORTROUTETRUCK_DATE <= CASE WHEN :DATE_FLAG = 0 THEN TRANSPORTROUTETRUCK_DATE ELSE :DATE_TO END OR TRANSPORTROUTETRUCK_DATE IS NULL) ", nativeQuery = true)
    List<TransportRouteTruck> findAllByAdvancedSearch(
            @Param("ROUTE_ID") Long routeId, 
            @Param("TRUCK_ID") Long truckId, 
            @Param("TRUCK_IDS") List<Long> truckIds,
            @Param("DATE_FLAG") Long dateFlag, 
            @Param("DATE_FROM") String dateFrom, 
            @Param("DATE_TO") String dateTo);
}