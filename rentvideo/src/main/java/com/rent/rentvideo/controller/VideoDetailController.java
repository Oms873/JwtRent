package com.rent.rentvideo.controller;

import com.rent.rentvideo.entity.VideoDetail;
import com.rent.rentvideo.services.VideoDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VideoDetailController {
    @Autowired
    private VideoDetailService videoDetailService;

    @GetMapping("/videos")
    public List<VideoDetail> getAllVideos() {
        return videoDetailService.getAllVideoDetails();
    }

    @PostMapping("/videos/add")
    public ResponseEntity<VideoDetail> addVideo(@RequestBody VideoDetail videoDetail) {
        return videoDetailService.addVideoDetail(videoDetail);
    }

    @PutMapping("/videos/update/{id}")
    public ResponseEntity<VideoDetail> updateVideo(@PathVariable Long id, @RequestBody VideoDetail videoDetail) {
        return videoDetailService.updateVideoDetail(id, videoDetail);
    }

    @DeleteMapping("/videos/delete/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        return videoDetailService.deleteVideoDetail(id);
    }
}
