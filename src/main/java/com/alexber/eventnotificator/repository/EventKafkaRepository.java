package com.alexber.eventnotificator.repository;

import com.alexber.eventnotificator.entity.eventnotification.EventNotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventKafkaRepository extends JpaRepository<EventNotificationEntity, Long> {

    @Query(value = """
            select *
            from notifications n
            where n.visitors @> cast(concat('[{"id":', :userId, '}]') as jsonb)
              and n.is_read = false
            order by n.created_at desc
            """, nativeQuery = true)
    List<EventNotificationEntity> findUnreadByVisitorId(@Param("userId") Long userId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = """
            update notifications n
            set is_read = true
            where n.id in (:ids)
              and n.visitors @> cast(concat('[{"id":', :userId, '}]') as jsonb)
            """, nativeQuery = true)
    int markReadForVisitor(@Param("userId") Long userId,
                           @Param("ids") List<Long> ids);

    @Modifying
    @Query(value = """
            DELETE FROM notifications
            WHERE created_at < NOW() - INTERVAL '7 days'
            """, nativeQuery = true)
    void deleteExpiredNotifications();
}
