package com.it211_hackathon_07.service.impl;

import com.it211_hackathon_07.exception.RoomNotFound;
import com.it211_hackathon_07.mapper.RoomMapper;
import com.it211_hackathon_07.model.dto.request.RoomDTORequest;
import com.it211_hackathon_07.model.dto.response.RoomDTOResponse;
import com.it211_hackathon_07.model.entity.Room;
import com.it211_hackathon_07.reponsitory.RoomRepository;
import com.it211_hackathon_07.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;
    private final ObjectMapper objectMapper;

// ko phan trang
    @Override
    public List<RoomDTOResponse> getRooms() {
        List<Room> list = roomRepository.findAll();
        return list.stream().map(roomMapper::ormToRoomResponse).toList();
    }

    // phan trang
    @Override
    public Page<RoomDTOResponse> getAllRooms(Integer page, Integer pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Room> pageResult = roomRepository.findAll(pageable);
        List<Room> content = pageResult.getContent();
        List<RoomDTOResponse> contentResult = content.stream().map(roomMapper::ormToRoomResponse).toList();
        return new PageImpl<>(
                contentResult, pageResult.getPageable(),pageResult.getTotalElements()
        );
    }

    // them
    @Override
    public RoomDTOResponse insertRoom(RoomDTORequest roomDTORequest) {
            Room room=roomMapper.dtoToRoom(roomDTORequest);
            Room result= roomRepository.save(room);
            return roomMapper.ormToRoomResponse(result);
    }

    // update toan bo
    @Override
    public RoomDTOResponse updateRoom(Long id, RoomDTORequest roomDTORequest) {
        roomRepository.findById(id).orElseThrow(()-> new RoomNotFound("Khong tim thay phong co ma: "+id));
        Room room=roomMapper.dtoToRoom(roomDTORequest);
        room.setId(id);
        Room result=roomRepository.save(room);
        return roomMapper.ormToRoomResponse(result);
    }

    // update 1 phan
    @Override
    public RoomDTOResponse updatePartialRoom(Long id, RoomDTORequest roomDTORequest) {
        Room room=roomRepository.findById(id).orElseThrow(()-> new RoomNotFound("Khong tim thay phong co ma: "+id));
        if(roomDTORequest.getIsDeleted()!=null){
            room.setIsDeleted(roomDTORequest.getIsDeleted());
        }
        if(roomDTORequest.getRoomNumber()!=null){
            room.setRoomNumber(roomDTORequest.getRoomNumber());
        }
        if(roomDTORequest.getRoomType()!=null){
            room.setRoomType(roomDTORequest.getRoomType());
        }
        if(roomDTORequest.getPricePerNight()!=null){
            room.setPricePerNight(roomDTORequest.getPricePerNight());
        }
        if(roomDTORequest.getStatus()!=null){
            room.setStatus(roomDTORequest.getStatus());
        }
        Room result = roomRepository.save(room);
        return roomMapper.ormToRoomResponse(result);
    }

    // xoa
    @Override
    public RoomDTOResponse deleteRoom(Long id) {
        Room room=roomRepository.findById(id).orElseThrow(()-> new RoomNotFound("Khong tim thay phong co ma: "+id));
        room.setIsDeleted(false);
        Room result=roomRepository.save(room);
        return roomMapper.ormToRoomResponse(result);
    }
}
