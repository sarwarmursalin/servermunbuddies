package com.nlbd.munbuddies.service;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link TaskerService}.
 */
@Generated
public class TaskerService__BeanDefinitions {
  /**
   * Get the bean definition for 'taskerService'.
   */
  public static BeanDefinition getTaskerServiceBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(TaskerService.class);
    beanDefinition.setInstanceSupplier(TaskerService::new);
    return beanDefinition;
  }
}
