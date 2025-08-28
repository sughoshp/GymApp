package com.example.gym.dto;

import lombok.Data;


import java.util.Date;
import java.util.List;

@Data
public class UserInfoDTO {
    private int id;
    private int age;
    private long height;
    private long currentWeight;
    private long bmi;
    private long targetWeight;
    private Integer userId;
    private Date startDate;
    private Date endDate;// Reference to User
    // Optionally, include IDs or summaries for related entities
    private Integer membershipId;
    private List<Integer> paymentIds;
    private List<Integer> bookingIds;
}
