package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.TblServiceTaker;
import com.nlbd.munbuddies.db.entity.TblTasker;
import com.nlbd.munbuddies.db.repository.TblServiceTakerRepository;
import com.nlbd.munbuddies.db.repository.TblTaskerRepository;
import com.nlbd.munbuddies.dto.UserResponse;
import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.dto.response.UserAvatarResponse;
import com.nlbd.munbuddies.dto.response.UserDetailsResponse;
import com.nlbd.munbuddies.utils.RestClient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
@SuppressWarnings("ALL")
public class UserDetailsService {
    private final TblTaskerRepository taskerRepository;
    private final TblServiceTakerRepository serviceTakerRepository;

    public Response getUserDetails(String email) {
        UserResponse userResponse = new RestClient<UserResponse>().getForEntity("http://localhost:8085/auth/getUser?email=" + email, UserResponse.class);

        if(userResponse == null || userResponse.getStatus() == Response.STATUS.ERROR){
            return Response.error("Could not retrieve the user info from auth with email = " + email);
        }
        Long userId = userResponse.getUser().getId();

        try {
            TblTasker tasker = taskerRepository.findByUserId(userId);
            if(tasker == null) {
                TblServiceTaker serviceTaker = serviceTakerRepository.findByUserId(userId);

                if(serviceTaker != null) {
                    return UserDetailsResponse.builder()
                            .userType("Service Taker")
                            .userDetails(serviceTaker)
                            .user(userResponse.getUser())
                            .build();
                }
                else{
                    return UserDetailsResponse.error("Could not find user details for userId " + userId);
                }
            }
            else{
                return UserDetailsResponse.builder()
                        .userType("Tasker")
                        .userDetails(tasker)
                        .user(userResponse.getUser())
                        .build();
            }
        }
        catch (Exception e){
            return UserDetailsResponse.error("Could not find user details for userId " + userId + ". exception = " + e.getMessage());
        }
    }

    public Response getUserAvatarUrl(long userId) {
        try {
            TblTasker tasker = taskerRepository.findByUserId(userId);
            if(tasker == null) {
                TblServiceTaker serviceTaker = serviceTakerRepository.findByUserId(userId);

                if(serviceTaker != null) {
                    return UserAvatarResponse.builder()
                            .userId(userId)
                            .userAvatarUrl(serviceTaker.getUserProfile().getAvatar())
                            .build();
                }
                else{
                    return UserDetailsResponse.error("Could not find user details for userId " + userId);
                }
            }
            else{
                return UserAvatarResponse.builder()
                        .userId(userId)
                        .userAvatarUrl(tasker.getUserProfile().getAvatar())
                        .build();
            }
        }
        catch (Exception e){
            return UserDetailsResponse.error("Could not find user details for userId " + userId + ". exception = " + e.getMessage());
        }
    }
}
