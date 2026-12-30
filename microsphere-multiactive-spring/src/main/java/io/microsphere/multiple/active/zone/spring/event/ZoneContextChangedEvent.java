package io.microsphere.multiple.active.zone.spring.event;

import io.microsphere.multiple.active.zone.ZoneContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.event.ApplicationContextEvent;

import java.beans.PropertyChangeEvent;
import java.util.List;

import static java.util.Collections.unmodifiableList;

/**
 * The {@link ApplicationEvent} raised when the {@link ZoneContext} is changed
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class ZoneContextChangedEvent extends ApplicationContextEvent {

    private final ZoneContext zoneContext;

    private final List<PropertyChangeEvent> propertyChangeEvents;

    /**
     * Create a new {@link ZoneContextChangedEvent}.
     *
     * @param context              the {@code ApplicationContext} that the event is raised for (must not be {@code null})
     * @param zoneContext          the {@link ZoneContext} that was changed
     * @param propertyChangeEvents the list of {@link PropertyChangeEvent}s
     */
    public ZoneContextChangedEvent(ApplicationContext context, ZoneContext zoneContext, List<PropertyChangeEvent> propertyChangeEvents) {
        super(context);
        this.zoneContext = zoneContext;
        this.propertyChangeEvents = unmodifiableList(propertyChangeEvents);
    }

    public ZoneContext getZoneContext() {
        return zoneContext;
    }

    public List<PropertyChangeEvent> getPropertyChangeEvents() {
        return propertyChangeEvents;
    }
}
