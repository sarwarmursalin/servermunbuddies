package com.nlbd.munbuddies;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link MunbuddiesApplication}.
 */
@Generated
public class ServermunbuddiesApplication__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static MunbuddiesApplication apply(RegisteredBean registeredBean,
                                            MunbuddiesApplication instance) {
    instance.serverPort = AutowiredFieldValueResolver.forRequiredField("serverPort").resolve(registeredBean);
    instance.applicationName = AutowiredFieldValueResolver.forRequiredField("applicationName").resolve(registeredBean);
    return instance;
  }
}
