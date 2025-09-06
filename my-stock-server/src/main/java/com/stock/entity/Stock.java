package com.stock.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Document(collection = "tickers") // 이 클래스를 MongoDB의 "stocks" 컬렉션에 매핑합니다.
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Stock {
    @Id // MongoDB의 _id 필드에 매핑합니다.
    @JsonProperty("id")
    private String id;
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("type")
    private String type;
    
    @Override
    public String toString() {
        return "Stock{id=" + id + ", ticker=" + ticker + ", name=" + name + ", type=" + type + "}";
    }
}
