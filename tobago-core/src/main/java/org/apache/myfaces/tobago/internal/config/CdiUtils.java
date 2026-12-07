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

import jakarta.enterprise.context.spi.CreationalContext;
import jakarta.enterprise.inject.spi.AnnotatedType;
import jakarta.enterprise.inject.spi.BeanManager;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.enterprise.inject.spi.InjectionTarget;
import jakarta.faces.FacesException;
import jakarta.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;

public class CdiUtils {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  private static final List<BeanHolder> BEAN_HOLDER_LIST = new ArrayList<>();

  private static final String CDI_SERVLET_CONTEXT_BEAN_MANAGER_ATTRIBUTE = "jakarta.enterprise.inject.spi.BeanManager";

  private CdiUtils() {
  }

  public static void injectAndPostConstruct(ServletContext servletContext, Object instance) {
    BeanManager beanManager = getBeanManager(servletContext);
    if (beanManager == null) {
      return;
    }
    AnnotatedType annotatedType = beanManager.createAnnotatedType(instance.getClass());
    InjectionTarget target = beanManager.getInjectionTargetFactory(annotatedType).createInjectionTarget(null);
    CreationalContext<?> creationalContext = beanManager.createCreationalContext(null);
    try {
      target.inject(instance, creationalContext);
      target.postConstruct(instance);
      BEAN_HOLDER_LIST.add(new BeanHolder(instance, creationalContext, target));
    } catch (Exception e) {
      throw new FacesException(e);
    }
  }

  private static void release(CreationalContext<?> creationalContext) {
    try {
      creationalContext.release();
    } catch (Exception ex) {
      LOG.warn("Exception while releasing creational context", ex);
    }
  }

  public static void preDestroy(ServletContext servletContext) {
    BeanManager beanManager = getBeanManager(servletContext);
    if (beanManager == null) {
      return;
    }
    for (BeanHolder beanHolder : BEAN_HOLDER_LIST) {
      CreationalContext<?> creationalContext = beanHolder.creationalContext;
      try {
        InjectionTarget target = beanHolder.injectionTarget;
        target.preDestroy(beanHolder.object);
      } catch (Exception e) {
        LOG.warn("Exception while destroying instance", e);
      } finally {
        release(creationalContext);
      }
    }
    BEAN_HOLDER_LIST.clear();
  }

  private static BeanManager getBeanManager(ServletContext servletContext) {
    if (servletContext == null) {
      return null;
    }
    BeanManager beanManager = (BeanManager) servletContext.getAttribute(CDI_SERVLET_CONTEXT_BEAN_MANAGER_ATTRIBUTE);
    if (beanManager == null) {
      try {
        InitialContext initialContext = new InitialContext();
        beanManager = (BeanManager) initialContext.lookup("java:comp/BeanManager");
      } catch (NamingException | NoClassDefFoundError e) {
        // ignore
      }
    }
    if (beanManager == null) {
      try {
        InitialContext initialContext = new InitialContext();
        beanManager = (BeanManager) initialContext.lookup("java:comp/env/BeanManager");
      } catch (NamingException | NoClassDefFoundError e) {
        // ignore
      }
    }
    if (beanManager == null) {
      try {
        beanManager = CDI.current().getBeanManager();
      } catch (Exception | LinkageError e) {
        // ignore
      }
    }
    return beanManager;
  }

  private record BeanHolder(Object object, CreationalContext<?> creationalContext, InjectionTarget injectionTarget) {
  }
}
