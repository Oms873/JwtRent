package com.rent.rentvideo.services;

import com.rent.rentvideo.entity.VideoDetail;
import com.rent.rentvideo.repository.VideoDetailRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoDetailService {
       private VideoDetailRepository videoDetailRepository;

       public VideoDetailService(VideoDetailRepository videoDetailRepository) {
           this.videoDetailRepository = videoDetailRepository;
       }

       public List<VideoDetail> getAllVideoDetails() {
           return videoDetailRepository.findAll();
       }

       public ResponseEntity<VideoDetail> addVideoDetail(VideoDetail videoDetail) {
           VideoDetail savedVideoDetail = videoDetailRepository.save(videoDetail);
           return ResponseEntity.ok(savedVideoDetail);
       }

       public ResponseEntity<VideoDetail> updateVideoDetail(Long id, VideoDetail videoDetailDetails) {
           return videoDetailRepository.findById(id).map(videoDetail -> {
               videoDetail.setTitle(videoDetailDetails.getTitle());
               videoDetail.setGenre(videoDetailDetails.getGenre());
               videoDetail.setAvailabilityStatus(videoDetailDetails.getAvailabilityStatus());
               videoDetail.setDirector(videoDetailDetails.getDirector());
               VideoDetail updatedVideoDetail = videoDetailRepository.save(videoDetail);
               return ResponseEntity.ok(updatedVideoDetail);
           }).orElse(ResponseEntity.notFound().build());
       }

       public ResponseEntity<Void> deleteVideoDetail(Long id) {
           return videoDetailRepository.findById(id).map(videoDetail -> {
               videoDetailRepository.delete(videoDetail);
               return ResponseEntity.noContent().<Void>build();
           }).orElse(ResponseEntity.notFound().build());
       }
}
