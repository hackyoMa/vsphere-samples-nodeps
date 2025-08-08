package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSystemInfo",
   propOrder = {"vendor", "model", "uuid", "otherIdentifyingInfo", "serialNumber"}
)
public class HostSystemInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vendor;
   @XmlElement(
      required = true
   )
   protected String model;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected List<HostSystemIdentificationInfo> otherIdentifyingInfo;
   protected String serialNumber;

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public String getModel() {
      return this.model;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public List<HostSystemIdentificationInfo> getOtherIdentifyingInfo() {
      if (this.otherIdentifyingInfo == null) {
         this.otherIdentifyingInfo = new ArrayList();
      }

      return this.otherIdentifyingInfo;
   }

   public String getSerialNumber() {
      return this.serialNumber;
   }

   public void setSerialNumber(String var1) {
      this.serialNumber = var1;
   }
}
