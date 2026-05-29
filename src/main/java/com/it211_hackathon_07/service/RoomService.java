package com.it211_hackathon_07.service;

import com.it211_hackathon_07.model.dto.request.RoomDTORequest;
import com.it211_hackathon_07.model.dto.response.RoomDTOResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RoomService {
    List<RoomDTOResponse> getRooms();
    Page<RoomDTOResponse> getAllRooms(Integer page, Integer pageSize);
    RoomDTOResponse insertRoom(RoomDTORequest roomDTORequest);
    RoomDTOResponse updateRoom(Long id,RoomDTORequest roomDTORequest);
    RoomDTOResponse updatePartialRoom(Long id, RoomDTORequest roomDTORequest);
    RoomDTOResponse deleteRoom(Long id);
}
