package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HealthUpdate",
   propOrder = {"entity", "healthUpdateInfoId", "id", "status", "remediation"}
)
public class HealthUpdate extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   @XmlElement(
      required = true
   )
   protected String healthUpdateInfoId;
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus status;
   @XmlElement(
      required = true
   )
   protected String remediation;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public String getHealthUpdateInfoId() {
      return this.healthUpdateInfoId;
   }

   public void setHealthUpdateInfoId(String var1) {
      this.healthUpdateInfoId = var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public ManagedEntityStatus getStatus() {
      return this.status;
   }

   public void setStatus(ManagedEntityStatus var1) {
      this.status = var1;
   }

   public String getRemediation() {
      return this.remediation;
   }

   public void setRemediation(String var1) {
      this.remediation = var1;
   }
}
