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

import org.apache.myfaces.test.el.MockValueExpression;
import org.apache.myfaces.tobago.component.Facets;
import org.apache.myfaces.tobago.component.LabelLayout;
import org.apache.myfaces.tobago.component.RendererTypes;
import org.apache.myfaces.tobago.component.Tags;
import org.apache.myfaces.tobago.component.UIOut;
import org.apache.myfaces.tobago.component.UISelectItem;
import org.apache.myfaces.tobago.component.UISelectItems;
import org.apache.myfaces.tobago.component.UISelectManyList;
import org.apache.myfaces.tobago.util.ComponentUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import jakarta.faces.component.behavior.AjaxBehavior;
import jakarta.faces.model.SelectItem;
import jakarta.faces.model.SelectItemGroup;
import java.io.IOException;
import java.util.Arrays;

public class SelectManyListRendererUnitTest extends RendererTestBase {

  @Test
  public void ajax() throws IOException {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Stratocaster");
    i1.setItemValue("Stratocaster");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Telecaster");
    i2.setItemValue("Telecaster");
    c.getChildren().add(i2);
    final AjaxBehavior behavior =
        (AjaxBehavior) facesContext.getApplication().createBehavior(AjaxBehavior.BEHAVIOR_ID);
    behavior.setExecute(Arrays.asList("textarea"));
    behavior.setRender(Arrays.asList("panel"));
    c.addClientBehavior("change", behavior);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyListAjax.html"), formattedResult());
  }

  @Test
  public void invalid() throws IOException {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Stratocaster");
    i1.setItemValue("Stratocaster");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Telecaster");
    i2.setItemValue("Telecaster");
    c.getChildren().add(i2);

    c.setValid(false);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_invalid.html"), formattedResult());
  }

  @Test
  public void placeholder() throws IOException {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Stratocaster");
    i1.setItemValue("Stratocaster");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Telecaster");
    i2.setItemValue("Telecaster");
    c.getChildren().add(i2);

    c.setPlaceholder("placeholder");

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_placeholder.html"), formattedResult());
  }

  @Test
  public void placeholderReadonly() throws IOException {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Stratocaster");
    i1.setItemValue("Stratocaster");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Telecaster");
    i2.setItemValue("Telecaster");
    c.getChildren().add(i2);

    c.setPlaceholder("placeholder");
    c.setReadonly(true);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_readonly-disabled_placeholder.html"),
        formattedResult());
  }

  @Test
  public void placeholderDisabled() throws IOException {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
    final UISelectItem i1 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i1");
    i1.setItemLabel("Stratocaster");
    i1.setItemValue("Stratocaster");
    c.getChildren().add(i1);
    final UISelectItem i2 = (UISelectItem) ComponentUtils.createComponent(
        facesContext, Tags.selectItem.componentType(), null, "i2");
    i2.setItemLabel("Telecaster");
    i2.setItemValue("Telecaster");
    c.getChildren().add(i2);

    c.setPlaceholder("placeholder");
    c.setDisabled(true);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_readonly-disabled_placeholder.html"),
        formattedResult());
  }

  @Test
  public void selectItemGroup() throws IOException {
    final UISelectManyList c = createManyListWithSelectItemGroups();
    c.setExpanded(false);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_selectItemGroup.html"), formattedResult());
  }

  @Test
  public void selectItemGroupExpanded() throws IOException {
    final UISelectManyList c = createManyListWithSelectItemGroups();
    c.setExpanded(true);

    c.encodeAll(facesContext);

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_selectItemGroup_expanded.html"),
        formattedResult());
  }

  private UISelectManyList createManyListWithSelectItemGroups() {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
    final UISelectItems items = (UISelectItems) ComponentUtils.createComponent(
        facesContext, Tags.selectItems.componentType(), null, "items");
    items.setValue(new SelectItem[]{
        new SelectItemGroup("B-type main-sequence stars", null, false,
            new SelectItem("Regulus"),
            new SelectItem("Algol A"),
            new SelectItem("Acrux")),
        new SelectItemGroup("G-type main-sequence stars", null, false,
            new SelectItem("Alpha Centauri A"),
            new SelectItem("Tau Ceti"),
            new SelectItem("51 Pegasi"))
    });
    c.getChildren().add(items);
    return c;
  }

  @Test
  public void labelFacet() throws IOException {
    final UISelectManyList c = (UISelectManyList) ComponentUtils.createComponent(
        facesContext, Tags.selectManyList.componentType(), RendererTypes.SelectManyList, "id");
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

    Assertions.assertEquals(loadHtml("renderer/selectManyList/selectManyList_label-facet.html"), formattedResult());
  }
}
