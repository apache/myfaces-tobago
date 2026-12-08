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

package org.apache.myfaces.tobago.example.demo;

import jakarta.faces.FacesWrapper;

import org.apache.myfaces.tobago.event.SortActionEvent;
import org.apache.myfaces.tobago.event.SortActionListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;

public class DemoSheetSortActionListener implements SortActionListener, FacesWrapper<SortActionListener> {

  private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  private SortActionListener wrapped;

  public DemoSheetSortActionListener(SortActionListener wrapped) {
    this.wrapped = wrapped;
    LOG.info("Init: {}", this.getClass().getName());
  }

  @Override
  public SortActionListener getWrapped() {
    return wrapped;
  }

  @Override
  public void processSort(final SortActionEvent event) {
    LOG.info("Sorting event: {}", event);
    wrapped.processSort(event);
  }
}
