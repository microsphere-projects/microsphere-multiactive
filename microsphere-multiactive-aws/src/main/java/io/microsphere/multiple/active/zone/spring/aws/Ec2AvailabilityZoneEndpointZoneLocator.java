package io.microsphere.multiple.active.zone.spring.aws;

import io.microsphere.multiple.active.zone.spring.AbstractZoneLocator;
import io.microsphere.multiple.active.zone.spring.ZoneLocator;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;

import static io.microsphere.multiple.active.zone.HttpUtils.doGet;
import static io.microsphere.multiple.active.zone.ZoneConstants.DEFAULT_TIMEOUT;
import static io.microsphere.multiple.active.zone.ZoneConstants.LOCATOR_TIMEOUT_PROPERTY_NAME;
import static org.springframework.util.StringUtils.hasText;

/**
 * Amazon EC2 Availability Zone Endpoint {@link ZoneLocator}
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see ZoneLocator
 * @since 1.0.0
 */
public class Ec2AvailabilityZoneEndpointZoneLocator extends AbstractZoneLocator implements EnvironmentAware {

    public static final String AVAILABILITY_ZONE_ENDPOINT_URI_PROPERTY_NAME = "EC2_AVAILABILITY_ZONE_ENDPOINT_URI";

    public static final String DEFAULT_AVAILABILITY_ZONE_ENDPOINT_URI = "http://169.254.169.254/latest/meta-data/placement/availability-zone";

    public static final int DEFAULT_ORDER = 15;

    private int timeout = DEFAULT_TIMEOUT;

    public Ec2AvailabilityZoneEndpointZoneLocator() {
        super(DEFAULT_ORDER);
    }

    @Override
    public boolean supports(Environment environment) {
        return true;
    }

    @Override
    public String locate(Environment environment) {
        String uri = getAvailabilityZoneEndpointURI(environment);
        String zone = null;
        if (hasText(uri)) {
            try {
                zone = doGet(uri, timeout);
                logger.info("The zone ['{}'] was located from the EC2 Availability Zone Endpoint[URI : '{}' , property name: '{}']", zone, uri,
                        AVAILABILITY_ZONE_ENDPOINT_URI_PROPERTY_NAME);
            } catch (Throwable e) {
                logger.error("Request Amazon EC2 Availability Zone Endpoint[URI : '{}'] failed", uri, e);
            }
        } else {
            logger.warn("The property [name : '{}'] of Amazon EC2 Availability Zone Endpoint can't be found",
                    AVAILABILITY_ZONE_ENDPOINT_URI_PROPERTY_NAME);
        }
        return zone;
    }

    private String getAvailabilityZoneEndpointURI(Environment environment) {
        return environment.getProperty(AVAILABILITY_ZONE_ENDPOINT_URI_PROPERTY_NAME, DEFAULT_AVAILABILITY_ZONE_ENDPOINT_URI);
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.timeout = environment.getProperty(LOCATOR_TIMEOUT_PROPERTY_NAME, int.class, DEFAULT_TIMEOUT);
    }
}
