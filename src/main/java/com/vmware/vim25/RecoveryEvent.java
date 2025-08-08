package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RecoveryEvent",
   propOrder = {"hostName", "portKey", "dvsUuid", "vnic"}
)
public class RecoveryEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected String portKey;
   protected String dvsUuid;
   protected String vnic;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public String getDvsUuid() {
      return this.dvsUuid;
   }

   public void setDvsUuid(String var1) {
      this.dvsUuid = var1;
   }

   public String getVnic() {
      return this.vnic;
   }

   public void setVnic(String var1) {
      this.vnic = var1;
   }
}
