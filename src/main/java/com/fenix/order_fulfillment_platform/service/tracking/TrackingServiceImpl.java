package com.fenix.order_fulfillment_platform.service.tracking;

import com.fenix.order_fulfillment_platform.config.tenant.TenantContext;
import com.fenix.order_fulfillment_platform.dto.request.*;
import com.fenix.order_fulfillment_platform.dto.response.*;
import com.fenix.order_fulfillment_platform.entity.*;
import com.fenix.order_fulfillment_platform.entity.enums.TrackingStatus;
import com.fenix.order_fulfillment_platform.exception.ResourceNotFoundException;
import com.fenix.order_fulfillment_platform.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TrackingServiceImpl implements TrackingService {

    private final TrackingRepository trackingRepo;
    private final TrackingEventRepository eventRepo;

    public TrackingServiceImpl(TrackingRepository trackingRepo,
                               TrackingEventRepository eventRepo) {
        this.trackingRepo = trackingRepo;
        this.eventRepo = eventRepo;
    }

    @Override
    public TrackingResponse createTracking(CreateTrackingRequest request) {

        Tracking t = new Tracking();
        t.setTenantId(TenantContext.getTenant());
        t.setFulfillmentId(request.fulfillmentId);
        t.setTrackingNumber(request.trackingNumber);
        t.setTrackingUrl(request.trackingUrl);
        t.setCarrier(request.carrier);
        t.setPrimary(request.primary);
        t.setStatus(TrackingStatus.LABEL_CREATED);
        // Manually set timestamps to avoid null constraint issues
        LocalDateTime now = LocalDateTime.now();
        t.setCreatedAt(now);
        t.setUpdatedAt(now);
        
        trackingRepo.save(t);
        return map(t);
    }

    @Override
    public TrackingResponse addEvent(UUID trackingId, AddTrackingEventRequest request) {

        Tracking t = find(trackingId);

        TrackingEvent e = new TrackingEvent();
        e.setTenantId(TenantContext.getTenant());
        e.setTrackingId(trackingId);
        e.setEventTime(request.eventTime);
        e.setEventCode(request.eventCode);
        e.setEventDescription(request.eventDescription);
        e.setEventCity(request.eventCity);
        e.setEventState(request.eventState);
        e.setEventCountry(request.eventCountry);
        e.setEventZip(request.eventZip);
        e.setSource(request.source);
        e.setEventHash(request.eventHash);
        // Manually set timestamps to avoid null constraint issues
        LocalDateTime now = LocalDateTime.now();
        e.setCreatedAt(now);
        e.setUpdatedAt(now);

        eventRepo.save(e);

        return map(t);
    }

    @Override
    public TrackingResponse getById(UUID trackingId) {
        return map(find(trackingId));
    }

    private Tracking find(UUID id) {
        Tracking t = trackingRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tracking not found"));

        if (!t.getTenantId().equals(TenantContext.getTenant()))
            throw new ResourceNotFoundException("Tracking not found");

        return t;
    }

    private TrackingResponse map(Tracking t) {

        TrackingResponse r = new TrackingResponse();
        r.id = t.getId();
        r.fulfillmentId = t.getFulfillmentId();
        r.trackingNumber = t.getTrackingNumber();
        r.trackingUrl = t.getTrackingUrl();
        r.carrier = t.getCarrier();
        r.status = t.getStatus();
        r.primary = t.getPrimary();
        r.lastEventAt = t.getLastEventAt();

        r.events = eventRepo.findByTrackingIdOrderByEventTimeAsc(t.getId())
                .stream().map(e -> {
                    TrackingEventResponse er = new TrackingEventResponse();
                    er.id = e.getId();
                    er.eventTime = e.getEventTime();
                    er.eventCode = e.getEventCode();
                    er.eventDescription = e.getEventDescription();
                    er.eventCity = e.getEventCity();
                    er.eventState = e.getEventState();
                    er.eventCountry = e.getEventCountry();
                    er.eventZip = e.getEventZip();
                    er.source = e.getSource();
                    er.eventHash = e.getEventHash();
                    return er;
                }).collect(Collectors.toList());

        return r;
    }
}
