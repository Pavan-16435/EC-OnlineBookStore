package com.book.repository.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.book.entity.mongo.UserRegisterMongo;

@Repository  
public interface UserRegisterMongoRepo extends MongoRepository<UserRegisterMongo,String>{

	


	
	
}
