package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsPortBlockedEvent",
   propOrder = {"portKey", "statusDetail", "runtimeInfo", "prevBlockState"}
)
public class DvsPortBlockedEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected String portKey;
   protected String statusDetail;
   protected DVPortStatus runtimeInfo;
   protected String prevBlockState;

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public String getStatusDetail() {
      return this.statusDetail;
   }

   public void setStatusDetail(String var1) {
      this.statusDetail = var1;
   }

   public DVPortStatus getRuntimeInfo() {
      return this.runtimeInfo;
   }

   public void setRuntimeInfo(DVPortStatus var1) {
      this.runtimeInfo = var1;
   }

   public String getPrevBlockState() {
      return this.prevBlockState;
   }

   public void setPrevBlockState(String var1) {
      this.prevBlockState = var1;
   }
}
