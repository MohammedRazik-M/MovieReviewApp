package com.razik.movies;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "reviews")
public class Review {
    @Id
    private ObjectId id;
    private String body;

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    //No Args Constructor
    public Review() {

    }

    //All Args Constructor
    public Review(ObjectId id, String body) {
        this.id = id;
        this.body = body;
    }

    public Review(String body) {
        this.body = body;
    }
}
