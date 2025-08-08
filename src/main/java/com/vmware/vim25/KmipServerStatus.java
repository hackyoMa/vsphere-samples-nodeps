package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "KmipServerStatus",
   propOrder = {"clusterId", "name", "status", "description"}
)
public class KmipServerStatus extends DynamicData {
   @XmlElement(
      required = true
   )
   protected KeyProviderId clusterId;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus status;
   @XmlElement(
      required = true
   )
   protected String description;

   public KeyProviderId getClusterId() {
      return this.clusterId;
   }

   public void setClusterId(KeyProviderId var1) {
      this.clusterId = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ManagedEntityStatus getStatus() {
      return this.status;
   }

   public void setStatus(ManagedEntityStatus var1) {
      this.status = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }
}
