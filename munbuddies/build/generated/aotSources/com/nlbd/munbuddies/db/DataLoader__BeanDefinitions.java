package com.nlbd.munbuddies.db;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link DataLoader}.
 */
@Generated
public class DataLoader__BeanDefinitions {
  /**
   * Get the bean definition for 'dataLoader'.
   */
  public static BeanDefinition getDataLoaderBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(DataLoader.class);
    beanDefinition.setInstanceSupplier(DataLoader::new);
    return beanDefinition;
  }
}
