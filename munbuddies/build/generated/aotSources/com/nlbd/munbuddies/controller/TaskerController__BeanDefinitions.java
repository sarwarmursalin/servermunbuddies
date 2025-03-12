package com.nlbd.munbuddies.controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link TaskerController}.
 */
@Generated
public class TaskerController__BeanDefinitions {
  /**
   * Get the bean definition for 'taskerController'.
   */
  public static BeanDefinition getTaskerControllerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(TaskerController.class);
    beanDefinition.setInstanceSupplier(TaskerController::new);
    return beanDefinition;
  }
}
