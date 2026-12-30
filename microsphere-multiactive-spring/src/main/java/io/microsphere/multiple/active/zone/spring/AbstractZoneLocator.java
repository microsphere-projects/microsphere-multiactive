package io.microsphere.multiple.active.zone.spring;

import io.microsphere.logging.Logger;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.core.Ordered;

import static io.microsphere.logging.LoggerFactory.getLogger;

/**
 * The abstract implementation of {@link ZoneLocator}
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public abstract class AbstractZoneLocator implements ZoneLocator, BeanNameAware, Ordered {

    protected final Logger logger = getLogger(getClass());

    protected String beanName;

    protected int order;

    public AbstractZoneLocator(int order) {
        setOrder(order);
    }

    @Override
    public final void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    @Override
    public final int getOrder() {
        return order;
    }

    public final void setOrder(int order) {
        this.order = order;
    }

    @Override
    public String toString() {
        return "ZoneLocator{" + "beanName='" + beanName + '\'' + ", order=" + order + '}';
    }

}
