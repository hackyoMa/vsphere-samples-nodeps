package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSHealthCheckConfig",
   propOrder = {"enable", "interval"}
)
@XmlSeeAlso({VMwareDVSHealthCheckConfig.class})
public class DVSHealthCheckConfig extends DynamicData {
   protected Boolean enable;
   protected Integer interval;

   public Boolean isEnable() {
      return this.enable;
   }

   public void setEnable(Boolean var1) {
      this.enable = var1;
   }

   public Integer getInterval() {
      return this.interval;
   }

   public void setInterval(Integer var1) {
      this.interval = var1;
   }
}
