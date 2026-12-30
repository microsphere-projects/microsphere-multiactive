package io.microsphere.multiple.active.zone.spring;

import org.springframework.core.env.Environment;

/**
 * The locator for zone
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public interface ZoneLocator {

    /**
     * Determines whether the current {@link ZoneLocator} supports the given {@link Environment}.
     *
     * @param environment the Spring {@link Environment}
     * @return {@code true} if the given environment is supported; otherwise, {@link #locate(Environment)} will not be invoked
     */
    boolean supports(Environment environment);

    /**
     * Locates the zone.
     *
     * @param environment the Spring {@link Environment}
     * @return the zone info, or {@code null} if the zone cannot be located
     */
    String locate(Environment environment);

}
