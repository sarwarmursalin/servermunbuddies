package com.nlbd.servermunbuddies.service;

import com.nlbd.servermunbuddies.db.entity.TblCategory;
import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import com.nlbd.servermunbuddies.db.entity.TblTasker;
import com.nlbd.servermunbuddies.db.entity.TblTaskerProfile;
import com.nlbd.servermunbuddies.db.repository.TblServiceRequestRepository;
import com.nlbd.servermunbuddies.db.repository.TblServiceStatusRepository;
import com.nlbd.servermunbuddies.db.repository.TblTaskerProfileRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class TaskerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblTaskerProfileRepository tblTaskerProfileRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;

    public TaskerService(TblServiceRequestRepository tblServiceRequestRepository,
                         TblTaskerProfileRepository tblTaskerProfileRepository,
                         TblServiceStatusRepository tblServiceStatusRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblTaskerProfileRepository = tblTaskerProfileRepository;
        this.tblServiceStatusRepository = tblServiceStatusRepository;
    }


    public List<TblServiceRequest> getTaskerTaskList(String filter, String serviceStatus, int offset, int count){
        return tblServiceRequestRepository.findAll();
    }

    public TblTasker updateTaskerProfile(long taskerId, String capability, String workSchedule, String location, String imageList,
                                         String videoList, TblCategory serviceCategory) {
        tblTaskerProfileRepository.save(new TblTaskerProfile());

        return new TblTasker();
    }

    public TblServiceRequest completeTaskMilestone(long serviceRequestId, long milestoneId) {
        return tblServiceRequestRepository.save(new TblServiceRequest());
    }

    public TblServiceRequest completeTask(long serviceRequestId) {
        TblServiceRequest tblServiceRequest = new TblServiceRequest();
        tblServiceRequest.setServiceStatus(tblServiceStatusRepository.getReferenceById(1L));
        return tblServiceRequestRepository.save(tblServiceRequest);
    }

    public TblServiceRequest rateTasker(long serviceRequestId, int rate, String suggestion) {
        TblServiceRequest tblServiceRequest = new TblServiceRequest();
        tblServiceRequest.getServiceDetails().setTaskerRating(rate);
        tblServiceRequest.getServiceDetails().setCompletionCommentForServiceTaker(suggestion);

        return tblServiceRequestRepository.save(tblServiceRequest);
    }
}
