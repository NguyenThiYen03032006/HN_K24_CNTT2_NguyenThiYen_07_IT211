package com.it211_hackathon_07.model.dto.response;

import com.it211_hackathon_07.model.entity.StatusType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RoomDTOResponse {
    private Long id;
    private String roomNumber;
    private String roomType;
    private Double pricePerNight;
    private StatusType status;
    private Boolean isDeleted;
}


