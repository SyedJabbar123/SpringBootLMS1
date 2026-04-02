package com.cwiztech.lms.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cwiztech.lms.model.TransportRoute;


public interface transportRouteRepository extends JpaRepository<TransportRoute, Long> {

    // Fetches all transport routes that are currently active in the system
    @Query(value = "select * from TBLTRANSPORTROUTE where ISACTIVE='Y'", nativeQuery = true)
    public List<TransportRoute> findActive();
	
    // Retrieves a specific transport route by its unique primary ID
    @Query(value = "select * from TBLTRANSPORTROUTE where TRANSPORTROUTE_ID = :id", nativeQuery = true)
    public TransportRoute findOne(@Param("id") Long id);
	
    // Performs a keyword search across both the Route Code and the Description for active routes
//    @Query(value = "SELECT * FROM TBLTRANSPORTROUTE "
//            + "WHERE (TRANSPORTROUTE_CODE LIKE %?1% OR TRANSPORTROUTE_DESC LIKE %?1%) "
//            + "AND ISACTIVE='Y'", nativeQuery = true)
//    List<TransportRoute> findBySearch(String search);

    /**
     * Advanced Search for active routes with multiple optional filters.
     * Logic: If a parameter is 0, that specific filter is ignored.
     * Filters include: Route Type, Color Category, and a specific List of Route IDs.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTROUTE "
            + "WHERE (ROUTETYPE_ID = CASE WHEN :ROUTETYPE_ID = 0 THEN ROUTETYPE_ID ELSE :ROUTETYPE_ID END OR ROUTETYPE_ID IS NULL) "
            + "AND (COLOUR_ID = CASE WHEN :COLOUR_ID = 0 THEN COLOUR_ID ELSE :COLOUR_ID END OR COLOUR_ID IS NULL) "
            + "AND (CASE WHEN :ROUTE_ID = 0 THEN 1=1 ELSE TRANSPORTROUTE_ID IN (:ROUTE_IDS) END) "
            + "AND ISACTIVE='Y'", nativeQuery = true)
    List<TransportRoute> findByAdvancedSearch(
            @Param("ROUTETYPE_ID") Long routeTypeId, 
            @Param("COLOUR_ID") Long colourId,
            @Param("ROUTE_ID") Long routeId,
            @Param("ROUTE_IDS") List<Long> routeIds);

    /**
     * Advanced Search for all routes (active and inactive).
     * Used for full system audits or historical data reporting.
     */
    @Query(value = "SELECT * FROM TBLTRANSPORTROUTE "
            + "WHERE (ROUTETYPE_ID = CASE WHEN :ROUTETYPE_ID = 0 THEN ROUTETYPE_ID ELSE :ROUTETYPE_ID END OR ROUTETYPE_ID IS NULL) "
            + "AND (COLOUR_ID = CASE WHEN :COLOUR_ID = 0 THEN COLOUR_ID ELSE :COLOUR_ID END OR COLOUR_ID IS NULL) "
            + "AND (CASE WHEN :ROUTE_ID = 0 THEN 1=1 ELSE TRANSPORTROUTE_ID IN (:ROUTE_IDS) END)", nativeQuery = true)
    List<TransportRoute> findAllByAdvancedSearch(
            @Param("ROUTETYPE_ID") Long routeTypeId, 
            @Param("COLOUR_ID") Long colourId,
            @Param("ROUTE_ID") Long routeId,
            @Param("ROUTE_IDS") List<Long> routeIds);
}
