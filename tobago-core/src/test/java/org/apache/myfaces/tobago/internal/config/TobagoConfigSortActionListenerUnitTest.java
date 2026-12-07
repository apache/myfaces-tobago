/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.apache.myfaces.tobago.internal.config;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

import org.apache.myfaces.tobago.config.TobagoConfig;
import org.apache.myfaces.tobago.event.DefaultSortActionListener;
import org.apache.myfaces.tobago.event.SortActionListener;
import org.apache.myfaces.tobago.exception.TobagoConfigurationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TobagoConfigSortActionListenerUnitTest extends AbstractTobagoTestBase {

  @Test
  public void testDefaultSortActionListener() {

    final TobagoConfig config = new TobagoConfig(getRequest().getServletContext(),
        "tobago-config-merge-0.xml");
    SortActionListener sortActionListener = config.getSortActionListener();
    Assertions.assertNotNull(sortActionListener);
    Assertions.assertEquals(DefaultSortActionListener.class.getName(), sortActionListener.getClass().getName());
  }

  @Test
  public void testSortActionListenerNoFacesWrapper() {
    TobagoConfigurationException exception = Assertions.assertThrows(TobagoConfigurationException.class,
        () -> new TobagoConfig(getRequest().getServletContext(),
            "tobago-config-sortActionListener-no-faces-wrapper.xml"));
    Assertions.assertNotNull(exception);
    Assertions.assertEquals("Class org.apache.myfaces.tobago.internal.config."
            + "TestSortActionListenerNoFacesWrapper is not implementing jakarta.faces.FacesWrapper",
        exception.getCause().getMessage());
  }

  @Test
  public void testSortActionListenerNoConstructor() {
    TobagoConfigurationException exception = Assertions.assertThrows(TobagoConfigurationException.class,
        () -> new TobagoConfig(getRequest().getServletContext(),
            "tobago-config-sortActionListener-no-constructor.xml"));
    Assertions.assertNotNull(exception);
    Assertions.assertEquals("java.lang.NoSuchMethodException: "
            + "org.apache.myfaces.tobago.internal.config.TestSortActionListenerNoConstructor"
            + ".<init>(org.apache.myfaces.tobago.event.SortActionListener)",
        exception.getCause().getMessage());
  }

  @Test
  public void testSortActionListenerWrongClass() {
    TobagoConfigurationException exception = Assertions.assertThrows(TobagoConfigurationException.class,
        () -> new TobagoConfig(getRequest().getServletContext(),
            "tobago-config-sortActionListener-wrong-class.xml"));
    Assertions.assertNotNull(exception);
    Assertions.assertEquals("java.lang.ClassNotFoundException: "
            + "org.apache.myfaces.tobago.internal.config.TestSortActionListener",
        exception.getCause().getMessage());
  }

  @Test
  public void testSortActionListenerWrongInterface() {
    TobagoConfigurationException exception = Assertions.assertThrows(TobagoConfigurationException.class,
        () -> new TobagoConfig(getRequest().getServletContext(),
            "tobago-config-sortActionListener-no-interface.xml"));
    Assertions.assertNotNull(exception);
    Assertions.assertEquals("Class org.apache.myfaces.tobago.internal.config."
            + "TestSortActionListenerNoSortActionListener is not implementing "
            + "org.apache.myfaces.tobago.event.SortActionListener",
        exception.getCause().getMessage());
  }

  @Test
  public void testSortActionListenerOverride() {
    try (SeContainer container = SeContainerInitializer.newInstance().disableDiscovery()
        .addProperty("org.apache.webbeans.spi.deployer.skipValidations", "true").initialize()) {

      servletContext.setAttribute("jakarta.enterprise.inject.spi.BeanManager", container.getBeanManager());
      final TobagoConfig config = new TobagoConfig(servletContext,
          "tobago-config-sortActionListener-0.xml", "tobago-config-sortActionListener-1.xml");

      SortActionListener sortActionListener = config.getSortActionListener();
      Assertions.assertNotNull(sortActionListener);
      Assertions.assertEquals(TestSortActionListener1.class.getName(), sortActionListener.getClass().getName());
      TestSortActionListener1 testSortActionListener1 = (TestSortActionListener1) sortActionListener;
      sortActionListener = testSortActionListener1.getWrapped();
      Assertions.assertNotNull(sortActionListener);
      Assertions.assertEquals(TestSortActionListener0.class.getName(), sortActionListener.getClass().getName());
      TestSortActionListener0 testSortActionListener0 = (TestSortActionListener0) sortActionListener;
      Assertions.assertTrue(testSortActionListener0.isInitialized());
      sortActionListener = testSortActionListener0.getWrapped();
      Assertions.assertNotNull(sortActionListener);
      Assertions.assertEquals(DefaultSortActionListener.class.getName(), sortActionListener.getClass().getName());
      config.destroy(servletContext);
      Assertions.assertTrue(testSortActionListener0.isDestroyed());
    }
  }
}
