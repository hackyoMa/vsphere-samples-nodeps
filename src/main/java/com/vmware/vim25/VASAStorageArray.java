package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VASAStorageArray",
   propOrder = {"name", "uuid", "vendorId", "modelId"}
)
public class VASAStorageArray extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String uuid;
   @XmlElement(
      required = true
   )
   protected String vendorId;
   @XmlElement(
      required = true
   )
   protected String modelId;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public String getVendorId() {
      return this.vendorId;
   }

   public void setVendorId(String var1) {
      this.vendorId = var1;
   }

   public String getModelId() {
      return this.modelId;
   }

   public void setModelId(String var1) {
      this.modelId = var1;
   }
}
