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

package org.apache.myfaces.tobago.internal.renderkit.renderer;

import jakarta.faces.application.FacesMessage;
import org.apache.myfaces.test.el.MockValueExpression;
import org.apache.myfaces.tobago.component.Facets;
import org.apache.myfaces.tobago.component.LabelLayout;
import org.apache.myfaces.tobago.component.RendererTypes;
import org.apache.myfaces.tobago.component.Tags;
import org.apache.myfaces.tobago.component.UIOut;
import org.apache.myfaces.tobago.component.UISelectItem;
import org.apache.myfaces.tobago.component.UISelectItems;
import org.apache.myfaces.tobago.component.UISelectManyCheckbox;
import org.apache.myfaces.tobago.util.ComponentUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class SelectManyCheckboxRendererUnitTest extends RendererTestBase {

  @Test
  public void itemLabel() throws IOException {
    final UISelectManyCheckbox c = (UISelectManyCheckbox) ComponentUtils.createComponent(
        facesContext, Tags.selectManyCheckbox.componentType(), RendererTypes.SelectManyCheckbox, "id");

    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Entry One");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Entry Two");
    c.getChildren().add(i2);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyCheckbox/selectManyCheckboxItemLabel.html"),
        formattedResult());
  }

  @Test
  public void itemIconAndImage() throws IOException {
    final UISelectManyCheckbox c = (UISelectManyCheckbox) ComponentUtils.createComponent(
        facesContext, Tags.selectManyCheckbox.componentType(), RendererTypes.SelectManyCheckbox, "id");

    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Entry One");
    i1.setItemIcon("icon-name");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Entry Two");
    i2.setItemImage("url");
    c.getChildren().add(i2);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyCheckbox/selectManyCheckboxItemLabel_iconImage.html"),
        formattedResult());
  }

  @Test
  public void messageFatal() throws IOException {
    final UISelectManyCheckbox c = (UISelectManyCheckbox) ComponentUtils.createComponent(
        facesContext, Tags.selectManyCheckbox.componentType(), RendererTypes.SelectManyCheckbox, "id");

    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Entry One");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Entry Two");
    c.getChildren().add(i2);

    final FacesMessage message = new FacesMessage(
        FacesMessage.SEVERITY_FATAL, "Custom fatal", "This is a custom fatal error");
    facesContext.addMessage(c.getClientId(facesContext), message);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyCheckbox/selectManyCheckboxFatal.html"),
        formattedResult());
  }

  @Test
  public void noSelectionOptionRendered() throws IOException {
    final UISelectManyCheckbox c = (UISelectManyCheckbox) ComponentUtils.createComponent(
        facesContext, Tags.selectManyCheckbox.componentType(), RendererTypes.SelectManyCheckbox, "id");

    final UISelectItem noSelectionOption = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "noSelectionOption");
    noSelectionOption.setItemLabel("Choose a value..");
    noSelectionOption.setNoSelectionOption(true);
    c.getChildren().add(noSelectionOption);
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Entry One");
    i1.setItemValue("Entry One");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Entry Two");
    i2.setItemValue("Entry Two");
    c.getChildren().add(i2);

    c.encodeAll(facesContext);

    Assertions.assertEquals(
        loadHtml("renderer/selectManyCheckbox/selectManyCheckboxNoSelectionOptionRendered.html"),
        formattedResult());
  }

  @Test
  public void noSelectionOptionNotRendered() throws IOException {
    final UISelectManyCheckbox c = (UISelectManyCheckbox) ComponentUtils.createComponent(
        facesContext, Tags.selectManyCheckbox.componentType(), RendererTypes.SelectManyCheckbox, "id");
    c.setValue(new String[] {"Entry One"});
    c.setRequired(true);

    final UISelectItem noSelectionOption = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "noSelectionOption");
    noSelectionOption.setItemLabel("Choose a value..");
    noSelectionOption.setNoSelectionOption(true);
    c.getChildren().add(noSelectionOption);
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Entry One");
    i1.setItemValue("Entry One");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Entry Two");
    i2.setItemValue("Entry Two");
    c.getChildren().add(i2);

    c.encodeAll(facesContext);

    Assertions.assertEquals(
        loadHtml("renderer/selectManyCheckbox/selectManyCheckboxNoSelectionOptionNotRendered.html"),
        formattedResult());
  }

  @Test
  public void labelFacet() throws IOException {
    final UISelectManyCheckbox c = (UISelectManyCheckbox) ComponentUtils.createComponent(
        facesContext, Tags.selectManyCheckbox.componentType(), RendererTypes.SelectManyCheckbox, "id");
    final UISelectItems items = (UISelectItems) ComponentUtils.createComponent(
        facesContext, Tags.selectItems.componentType(), null, "items");
    items.setVar("item");
    items.setValue(getSelectItemSample(3));
    items.setValueExpression("itemValue", new MockValueExpression("#{item.value}", String.class));
    items.setValueExpression("itemLabel", new MockValueExpression("#{item.label}", String.class));
    items.setValueExpression("itemDisabled", new MockValueExpression("#{item.disabled}", Boolean.class));
    final UIOut out = (UIOut) ComponentUtils.createComponent(
        facesContext, Tags.out.componentType(), RendererTypes.Out, "out");
    out.setValueExpression("value", new MockValueExpression("#{item.label}", String.class));
    out.setLabelLayout(LabelLayout.skip);
    ComponentUtils.setFacet(items, Facets.label, out);
    c.getChildren().add(items);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyCheckbox/selectManyCheckboxLabelFacet.html"),
        formattedResult());
  }
}
