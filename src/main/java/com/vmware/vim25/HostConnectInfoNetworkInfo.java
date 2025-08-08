package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConnectInfoNetworkInfo",
   propOrder = {"summary"}
)
@XmlSeeAlso({HostNewNetworkConnectInfo.class})
public class HostConnectInfoNetworkInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected NetworkSummary summary;

   public NetworkSummary getSummary() {
      return this.summary;
   }

   public void setSummary(NetworkSummary var1) {
      this.summary = var1;
   }
}
