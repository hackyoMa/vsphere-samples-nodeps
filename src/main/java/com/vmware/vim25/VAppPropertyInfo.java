package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppPropertyInfo",
   propOrder = {"key", "classId", "instanceId", "id", "category", "label", "type", "typeReference", "userConfigurable", "defaultValue", "value", "description"}
)
public class VAppPropertyInfo extends DynamicData {
   protected int key;
   protected String classId;
   protected String instanceId;
   protected String id;
   protected String category;
   protected String label;
   protected String type;
   protected String typeReference;
   protected Boolean userConfigurable;
   protected String defaultValue;
   protected String value;
   protected String description;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public String getClassId() {
      return this.classId;
   }

   public void setClassId(String var1) {
      this.classId = var1;
   }

   public String getInstanceId() {
      return this.instanceId;
   }

   public void setInstanceId(String var1) {
      this.instanceId = var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getCategory() {
      return this.category;
   }

   public void setCategory(String var1) {
      this.category = var1;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String var1) {
      this.label = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getTypeReference() {
      return this.typeReference;
   }

   public void setTypeReference(String var1) {
      this.typeReference = var1;
   }

   public Boolean isUserConfigurable() {
      return this.userConfigurable;
   }

   public void setUserConfigurable(Boolean var1) {
      this.userConfigurable = var1;
   }

   public String getDefaultValue() {
      return this.defaultValue;
   }

   public void setDefaultValue(String var1) {
      this.defaultValue = var1;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }
}
