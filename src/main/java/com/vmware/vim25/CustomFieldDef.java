package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomFieldDef",
   propOrder = {"key", "name", "type", "managedObjectType", "fieldDefPrivileges", "fieldInstancePrivileges"}
)
public class CustomFieldDef extends DynamicData {
   protected int key;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String type;
   protected String managedObjectType;
   protected PrivilegePolicyDef fieldDefPrivileges;
   protected PrivilegePolicyDef fieldInstancePrivileges;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getManagedObjectType() {
      return this.managedObjectType;
   }

   public void setManagedObjectType(String var1) {
      this.managedObjectType = var1;
   }

   public PrivilegePolicyDef getFieldDefPrivileges() {
      return this.fieldDefPrivileges;
   }

   public void setFieldDefPrivileges(PrivilegePolicyDef var1) {
      this.fieldDefPrivileges = var1;
   }

   public PrivilegePolicyDef getFieldInstancePrivileges() {
      return this.fieldInstancePrivileges;
   }

   public void setFieldInstancePrivileges(PrivilegePolicyDef var1) {
      this.fieldInstancePrivileges = var1;
   }
}
