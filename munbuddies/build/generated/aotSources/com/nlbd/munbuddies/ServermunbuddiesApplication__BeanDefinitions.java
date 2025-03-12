package com.nlbd.munbuddies;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.annotation.ConfigurationClassUtils;

/**
 * Bean definitions for {@link MunbuddiesApplication}.
 */
@Generated
public class ServermunbuddiesApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'servermunbuddiesApplication'.
   */
  public static BeanDefinition getServermunbuddiesApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(MunbuddiesApplication.class);
    beanDefinition.setTargetType(MunbuddiesApplication.class);
    ConfigurationClassUtils.initializeConfigurationClass(MunbuddiesApplication.class);
    InstanceSupplier<MunbuddiesApplication> instanceSupplier = InstanceSupplier.using(ServermunbuddiesApplication$$SpringCGLIB$$0::new);
    instanceSupplier = instanceSupplier.andThen(ServermunbuddiesApplication__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
