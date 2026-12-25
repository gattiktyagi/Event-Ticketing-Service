package com.gattik.project.service;

import com.gattik.project.dto.EventRequest;
import com.gattik.project.dto.EventResponse;
import com.gattik.project.entity.Event;
import com.gattik.project.repository.EventRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EventService {
    private final EventRepository eventRepository;

    public List<EventResponse> findAll() {
        return eventRepository.findAll()
                .stream()
                .map(this::mapEvent)
                .toList();
    }
    public EventResponse findById(UUID id) {
        Event event = eventRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        return mapEvent(event);
    }
    @Transactional
    public EventResponse createEvent(EventRequest eventRequest) {
        Event event = new Event();
        event.setTitle(eventRequest.eventTitle());
        event.setDescription(eventRequest.eventDescription());
        event.setEventDate(eventRequest.eventDate());
        event.setTotalSeats(eventRequest.totalSeats());
        event.setAvailableSeats(eventRequest.totalSeats());
        Event savedEvent = eventRepository.save(event);
        return mapEvent(savedEvent);
    }
    private EventResponse mapEvent(Event event){
        return new EventResponse(event.getId(),event.getTitle(),event.getDescription(),event.getEventDate(),event.getTotalSeats(),event.getAvailableSeats());
    }
}
