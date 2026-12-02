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

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.model.SelectItem;
import jakarta.faces.model.SelectItemGroup;
import jakarta.inject.Named;

@RequestScoped
@Named
public class SelectItemGroupController {

  private final SelectItem[] planetGroups;

  public SelectItemGroupController() {
    planetGroups = new SelectItem[]{
        new SelectItemGroup("Terrestrial Planets", null, false,
            new SelectItem("Mercury"),
            new SelectItem("Venus"),
            new SelectItem("Earth"),
            new SelectItem("Mars")),
        new SelectItemGroup("Gas Giants", null, false,
            new SelectItem("Jupiter"),
            new SelectItem("Saturn")),
        new SelectItemGroup("Ice Giants", null, false,
            new SelectItem("Uranus"),
            new SelectItem("Neptune"))
    };
  }

  public SelectItem[] getPlanetGroups() {
    return planetGroups;
  }
}
