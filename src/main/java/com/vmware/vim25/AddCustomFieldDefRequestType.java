package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddCustomFieldDefRequestType",
   propOrder = {"_this", "name", "moType", "fieldDefPolicy", "fieldPolicy"}
)
public class AddCustomFieldDefRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   protected String moType;
   protected PrivilegePolicyDef fieldDefPolicy;
   protected PrivilegePolicyDef fieldPolicy;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getMoType() {
      return this.moType;
   }

   public void setMoType(String var1) {
      this.moType = var1;
   }

   public PrivilegePolicyDef getFieldDefPolicy() {
      return this.fieldDefPolicy;
   }

   public void setFieldDefPolicy(PrivilegePolicyDef var1) {
      this.fieldDefPolicy = var1;
   }

   public PrivilegePolicyDef getFieldPolicy() {
      return this.fieldPolicy;
   }

   public void setFieldPolicy(PrivilegePolicyDef var1) {
      this.fieldPolicy = var1;
   }
}
