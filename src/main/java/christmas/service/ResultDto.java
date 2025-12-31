package christmas.service;

import christmas.domain.Event;

import java.util.List;
import java.util.Map;

public record ResultDto (Map<Event,Integer> events, int total){
}
