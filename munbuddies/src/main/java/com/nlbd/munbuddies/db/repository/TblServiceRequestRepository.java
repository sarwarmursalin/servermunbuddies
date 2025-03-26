package com.nlbd.munbuddies.db.repository;

import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblServiceRequestRepository extends JpaRepository<TblServiceRequest, Long> {

    /**
     * Finds service requests that match a tasker's category
     *
     * @param taskerId The ID of the tasker
     * @return List of matching service requests
     */
    @Query("SELECT sr FROM TblServiceRequest sr " +
            "JOIN sr.serviceCategory c " +
            "WHERE c.id IN (SELECT t.serviceCategory.id FROM TblTasker t WHERE t.id = :taskerId) " +
            "AND sr.serviceStatus.serviceStatus = 'OPEN' " +
            "AND sr.choosenTasker IS NULL")
    List<TblServiceRequest> findMatchingJobsForTasker(@Param("taskerId") Long taskerId);

    @Query("SELECT sr FROM TblServiceRequest sr " +
            "WHERE sr.serviceRequestCreator.id = :serviceTakerId ")
    List<TblServiceRequest> findMyPostedJobsAsAServiceTaker(@Param("serviceTakerId") Long serviceTakerId);

    @Query("SELECT sr FROM TblServiceRequest sr " +
            "WHERE sr.choosenTasker.id = :taskerId ")
    List<TblServiceRequest> findServiceRequestWhereIAmChosenTasker(@Param("taskerId") Long taskerId);

    /**
     * Finds all service requests assigned to a specific tasker
     *
     * @param taskerId The ID of the tasker
     * @return List of service requests
     */
    @Query("SELECT sr FROM TblServiceRequest sr " +
            "WHERE sr.choosenTasker.id = :taskerId")
    List<TblServiceRequest> findByChoosenTaskerId(@Param("taskerId") Long taskerId);

    /**
     * Finds all service requests assigned to a specific tasker with the given status
     *
     * @param taskerId The ID of the tasker
     * @param statusName The name of the status
     * @return List of service requests
     */
    @Query("SELECT sr FROM TblServiceRequest sr " +
            "WHERE sr.choosenTasker.id = :taskerId " +
            "AND sr.serviceStatus.serviceStatus = :statusName")
    List<TblServiceRequest> findByChoosenTaskerIdAndStatusName(
            @Param("taskerId") Long taskerId,
            @Param("statusName") String statusName);
}