package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EsxAgentHostManagerUpdateConfigRequestType",
   propOrder = {"_this", "configInfo"}
)
public class EsxAgentHostManagerUpdateConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostEsxAgentHostManagerConfigInfo configInfo;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostEsxAgentHostManagerConfigInfo getConfigInfo() {
      return this.configInfo;
   }

   public void setConfigInfo(HostEsxAgentHostManagerConfigInfo var1) {
      this.configInfo = var1;
   }
}
