package com.codewithsanto.examplejpaadapter1.repository;

import com.codewithsanto.examplejpaadapter1.model.Song;
import org.springframework.data.mongodb.repository.MongoRepository;

//import java.util.List;

public interface SongRepository extends MongoRepository<Song,String> {
    //List<Song> findByArtist(String artist);
}
