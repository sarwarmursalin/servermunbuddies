package com.nlbd.munbuddies.config;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.ConfigurationClassUtils;

/**
 * Bean definitions for {@link DateTimeSerializationDeSerializationConfig}.
 */
@Generated
public class DateTimeSerializationDeSerializationConfig__BeanDefinitions {
  /**
   * Get the bean definition for 'dateTimeSerializationDeSerializationConfig'.
   */
  public static BeanDefinition getDateTimeSerializationDeSerializationConfigBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(DateTimeSerializationDeSerializationConfig.class);
    beanDefinition.setTargetType(DateTimeSerializationDeSerializationConfig.class);
    ConfigurationClassUtils.initializeConfigurationClass(DateTimeSerializationDeSerializationConfig.class);
    beanDefinition.setInstanceSupplier(DateTimeSerializationDeSerializationConfig$$SpringCGLIB$$0::new);
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'jacksonObjectMapperBuilderCustomizer'.
   */
  private static BeanInstanceSupplier<Jackson2ObjectMapperBuilderCustomizer> getJacksonObjectMapperBuilderCustomizerInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<Jackson2ObjectMapperBuilderCustomizer>forFactoryMethod(DateTimeSerializationDeSerializationConfig$$SpringCGLIB$$0.class, "jacksonObjectMapperBuilderCustomizer")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("dateTimeSerializationDeSerializationConfig", DateTimeSerializationDeSerializationConfig.class).jacksonObjectMapperBuilderCustomizer());
  }

  /**
   * Get the bean definition for 'jacksonObjectMapperBuilderCustomizer'.
   */
  public static BeanDefinition getJacksonObjectMapperBuilderCustomizerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(Jackson2ObjectMapperBuilderCustomizer.class);
    beanDefinition.setFactoryBeanName("dateTimeSerializationDeSerializationConfig");
    beanDefinition.setInstanceSupplier(getJacksonObjectMapperBuilderCustomizerInstanceSupplier());
    return beanDefinition;
  }
}
