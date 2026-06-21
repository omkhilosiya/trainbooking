//package com.omjainkhilosiya.trainbooking.Controller;
//
//import com.omjainkhilosiya.trainbooking.Entity.Train;
//import com.omjainkhilosiya.trainbooking.Service.TrainService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/trains")
//@CrossOrigin
//public class TrainController {
//
//    @Autowired
//    private TrainService trainService;
//
//    @GetMapping
//    public List<Train> list() {
//        return trainService.getAllTrains();
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Train> getById(@PathVariable String id) {
//        return trainService.getTrainById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public Train create(@RequestBody Train train) {
//        return trainService.createTrain(train);
//    }
//}
