package com.it211_hackathon_07.model.dto.request;

import com.it211_hackathon_07.model.entity.StatusType;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RoomDTORequest {
    @NotNull(message = "So phong khong duoc de trong")
    private String roomNumber;

    @NotNull(message = "Loai phong khong duoc de trong")
    private String roomType;

    @NotNull
    @Min(value = 1,message = "Gia phong 1 dem phai lon hon 0")
    private Double pricePerNight;

    @NotNull
    private StatusType status;
    @NotNull
    private Boolean isDeleted;
}
