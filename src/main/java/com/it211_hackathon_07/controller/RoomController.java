package com.it211_hackathon_07.controller;

import com.it211_hackathon_07.model.dto.request.RoomDTORequest;
import com.it211_hackathon_07.model.dto.response.ApiDataResponse;
import com.it211_hackathon_07.model.dto.response.RoomDTOResponse;
import com.it211_hackathon_07.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<RoomDTOResponse>>> getRooms() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lay danh sach phong thanh cong",
                roomService.getRooms(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/pagination")
    public ResponseEntity<ApiDataResponse<Page<RoomDTOResponse>>> getMadicationPaging(@RequestParam(name = "page", defaultValue = "1") Integer page) {
        Integer pageSize = 5;
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lay danh sach phong trang " + page + " thanh cong",
                roomService.getAllRooms(page - 1, pageSize),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<RoomDTOResponse>> insertRoom(@Valid @RequestBody RoomDTORequest roomDTORequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Them moi phong thanh cong",
                roomService.insertRoom(roomDTORequest),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<RoomDTOResponse>> updateRoom(@PathVariable Long id, @Valid @RequestBody RoomDTORequest roomDTORequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cap nhat thong tin phong thanh cong",
                roomService.updateRoom(id, roomDTORequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<RoomDTOResponse>> updatePartialRoom(@PathVariable Long id, @RequestBody RoomDTORequest roomDTORequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cap nhat thong tin phong thanh cong",
                roomService.updatePartialRoom(id, roomDTORequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    // xoa mem
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<RoomDTOResponse>> deleteRoom(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xoa phong thanh cong",
                roomService.deleteRoom(id),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
