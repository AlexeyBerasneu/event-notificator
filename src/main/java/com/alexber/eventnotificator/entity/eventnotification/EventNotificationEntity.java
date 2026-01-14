package com.alexber.eventnotificator.entity.eventnotification;

import com.alexber.eventnotificator.kafka.entity.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "notifications")
public class EventNotificationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "eventId must not be null.")
    @Positive(message = "eventId must be greater than 0.")
    @Column(name = "event_id", nullable = false)
    private Long eventId;

    @Positive(message = "changedBy must be greater than 0.")
    @Column(name = "changed_by", nullable = false)
    private Long changedBy;

    @NotNull(message = "ownerId must not be null.")
    @Positive(message = "ownerId must be greater than 0.")
    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @NotNull(message = "name must not be null.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "name", columnDefinition = "jsonb", nullable = false)
    private FieldChangeString name;

    @NotNull(message = "maxPlaces must not be null.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "max_places", columnDefinition = "jsonb", nullable = false)
    private FieldChangeInteger maxPlaces;

    @NotNull(message = "date must not be null.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "date", columnDefinition = "jsonb", nullable = false)
    private FieldChangeDateTime date;

    @NotNull(message = "cost must not be null.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "cost", columnDefinition = "jsonb", nullable = false)
    private FieldChangeInteger cost;

    @NotNull(message = "duration must not be null.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "duration", columnDefinition = "jsonb", nullable = false)
    private FieldChangeInteger duration;

    @NotNull(message = "locationId must not be null.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "location_id", columnDefinition = "jsonb", nullable = false)
    private FieldChangeLong locationId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "visitors", columnDefinition = "jsonb", nullable = false)
    private List<Visitor> visitors = new ArrayList<>();

    @Column(name = "is_read", nullable = false)
    private boolean read = false;

    @NotNull(message = "createdAt must not be null.")
    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    public EventNotificationEntity() {
    }

    public EventNotificationEntity(Long eventId, Long changedBy, Long ownerId, FieldChangeString name, FieldChangeInteger maxPlaces, FieldChangeDateTime date, FieldChangeInteger cost, FieldChangeInteger duration, FieldChangeLong locationId, List<Visitor> visitors) {
        this.eventId = eventId;
        this.changedBy = changedBy;
        this.ownerId = ownerId;
        this.name = name;
        this.maxPlaces = maxPlaces;
        this.date = date;
        this.cost = cost;
        this.duration = duration;
        this.locationId = locationId;
        this.visitors = visitors;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public Long getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(Long changedBy) {
        this.changedBy = changedBy;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public FieldChangeString getName() {
        return name;
    }

    public void setName(FieldChangeString name) {
        this.name = name;
    }

    public FieldChangeInteger getMaxPlaces() {
        return maxPlaces;
    }

    public void setMaxPlaces(FieldChangeInteger maxPlaces) {
        this.maxPlaces = maxPlaces;
    }

    public FieldChangeDateTime getDate() {
        return date;
    }

    public void setDate(FieldChangeDateTime date) {
        this.date = date;
    }

    public FieldChangeInteger getCost() {
        return cost;
    }

    public void setCost(FieldChangeInteger cost) {
        this.cost = cost;
    }

    public FieldChangeInteger getDuration() {
        return duration;
    }

    public void setDuration(FieldChangeInteger duration) {
        this.duration = duration;
    }

    public FieldChangeLong getLocationId() {
        return locationId;
    }

    public void setLocationId(FieldChangeLong locationId) {
        this.locationId = locationId;
    }

    public List<Visitor> getVisitors() {
        return visitors;
    }

    public void setVisitors(List<Visitor> listOfVisitors) {
        this.visitors = listOfVisitors;
    }
}
