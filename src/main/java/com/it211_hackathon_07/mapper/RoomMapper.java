package com.it211_hackathon_07.mapper;

import com.it211_hackathon_07.model.dto.request.RoomDTORequest;
import com.it211_hackathon_07.model.dto.response.RoomDTOResponse;
import com.it211_hackathon_07.model.entity.Room;
import org.springframework.stereotype.Component;

@Component
public class RoomMapper {
    public Room dtoToRoom (RoomDTORequest roomDTORequest){
        return  Room.builder()
                .roomType(roomDTORequest.getRoomType())
                .roomNumber(roomDTORequest.getRoomNumber())
                .pricePerNight(roomDTORequest.getPricePerNight())
                .status(roomDTORequest.getStatus())
                .isDeleted(roomDTORequest.getIsDeleted())
                .build();
    }

    public RoomDTOResponse ormToRoomResponse(Room room){
        return RoomDTOResponse.builder()
                .roomType(room.getRoomType())
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .pricePerNight(room.getPricePerNight())
                .status(room.getStatus())
                .isDeleted(room.getIsDeleted())
                .build();
    }

}
