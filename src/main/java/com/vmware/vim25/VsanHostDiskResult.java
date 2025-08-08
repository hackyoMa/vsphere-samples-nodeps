package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostDiskResult",
   propOrder = {"disk", "state", "vsanUuid", "error", "degraded"}
)
public class VsanHostDiskResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostScsiDisk disk;
   @XmlElement(
      required = true
   )
   protected String state;
   protected String vsanUuid;
   protected LocalizedMethodFault error;
   protected Boolean degraded;

   public HostScsiDisk getDisk() {
      return this.disk;
   }

   public void setDisk(HostScsiDisk var1) {
      this.disk = var1;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public String getVsanUuid() {
      return this.vsanUuid;
   }

   public void setVsanUuid(String var1) {
      this.vsanUuid = var1;
   }

   public LocalizedMethodFault getError() {
      return this.error;
   }

   public void setError(LocalizedMethodFault var1) {
      this.error = var1;
   }

   public Boolean isDegraded() {
      return this.degraded;
   }

   public void setDegraded(Boolean var1) {
      this.degraded = var1;
   }
}
