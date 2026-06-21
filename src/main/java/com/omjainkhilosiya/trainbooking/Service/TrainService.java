//package com.omjainkhilosiya.trainbooking.Service;
//
//import com.omjainkhilosiya.trainbooking.Entity.Train;
//import org.springframework.stereotype.Service;
//
//import javax.annotation.PostConstruct;
//import java.util.*;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Service
//public class TrainService {
//
//    private final Map<String, Train> trains = new ConcurrentHashMap<>();
//
//    @PostConstruct
//    public void init() {
//        // Seed with a sample train
//        Train t = new Train(UUID.randomUUID().toString(), "12345", new ArrayList<>(), new HashMap<>(), new ArrayList<>());
//        trains.put(t.getTrainId(), t);
//    }
//
//    public List<Train> getAllTrains() {
//        return new ArrayList<>(trains.values());
//    }
//
//    public Optional<Train> getTrainById(String id) {
//        return Optional.ofNullable(trains.get(id));
//    }
//
//    public Train createTrain(Train train) {
//        if (train.getTrainId() == null || train.getTrainId().isEmpty()) {
//            train.setTrainId(UUID.randomUUID().toString());
//        }
//        trains.put(train.getTrainId(), train);
//        return train;
//    }
//}
