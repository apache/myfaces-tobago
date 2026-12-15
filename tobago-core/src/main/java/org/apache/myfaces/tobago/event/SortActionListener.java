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

package org.apache.myfaces.tobago.event;

import jakarta.faces.event.FacesListener;

/**
 * Handles sorting for a sheet. The application-wide listener is used when the sheet has no
 * {@code sortActionListener} method expression. Without a configured listener, Tobago uses
 * {@link DefaultSortActionListener}.
 *
 * <p>A configured listener must also implement {@link jakarta.faces.FacesWrapper} and provide a public constructor
 * accepting a {@code SortActionListener} to wrap the previously configured listener and delegate to it.</p>
 *
 * <p>For example, the following listener delegates to the existing sorting implementation:</p>
 * <pre>{@code
 * package example;
 *
 * import jakarta.faces.FacesWrapper;
 * import org.apache.myfaces.tobago.event.SortActionEvent;
 * import org.apache.myfaces.tobago.event.SortActionListener;
 *
 * public class MySortActionListener implements SortActionListener, FacesWrapper<SortActionListener> {
 *   private final SortActionListener wrapped;
 *
 *   public MySortActionListener(SortActionListener wrapped) {
 *     this.wrapped = wrapped;
 *   }
 *
 *   public SortActionListener getWrapped() {
 *     return wrapped;
 *   }
 *
 *   public void processSort(SortActionEvent event) {
 *     // Add application-specific handling here.
 *     wrapped.processSort(event);
 *   }
 * }
 * }</pre>
 *
 * <p>Register the class in {@code WEB-INF/tobago-config.xml} or {@code META-INF/tobago-config.xml}:</p>
 * <pre>{@code
 * <tobago-config xmlns="http://myfaces.apache.org/tobago/tobago-config"
 *                xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
 *                xsi:schemaLocation="http://myfaces.apache.org/tobago/tobago-config
 *                https://myfaces.apache.org/tobago/tobago-config-6.14.xsd"
 *                version="6.14">
 *   <sort-action-listener>example.MySortActionListener</sort-action-listener>
 * </tobago-config>
 * }</pre>
 *
 * <p>Listeners are wrapped in the order in which the Tobago configuration files are processed.
 * The last configured listener is the outermost wrapper and receives the sort event first.
 * If each listener delegates to its wrapped listener, the event eventually reaches the
 * {@link DefaultSortActionListener}.</p>
 *
 */
public interface SortActionListener extends FacesListener {

  /**
   * Sorts the sheet in response to a sort request.
   *
   * @param sortActionEvent the event containing the sheet and, when available, the relevant column
   */
  void processSort(SortActionEvent sortActionEvent);

}
