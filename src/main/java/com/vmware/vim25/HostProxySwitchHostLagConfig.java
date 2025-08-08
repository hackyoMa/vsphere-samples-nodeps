package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProxySwitchHostLagConfig",
   propOrder = {"lagKey", "lagName", "uplinkPort"}
)
public class HostProxySwitchHostLagConfig extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String lagKey;
   protected String lagName;
   protected List<KeyValue> uplinkPort;

   public String getLagKey() {
      return this.lagKey;
   }

   public void setLagKey(String var1) {
      this.lagKey = var1;
   }

   public String getLagName() {
      return this.lagName;
   }

   public void setLagName(String var1) {
      this.lagName = var1;
   }

   public List<KeyValue> getUplinkPort() {
      if (this.uplinkPort == null) {
         this.uplinkPort = new ArrayList();
      }

      return this.uplinkPort;
   }
}
