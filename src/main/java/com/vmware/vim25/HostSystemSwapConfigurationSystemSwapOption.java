package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSystemSwapConfigurationSystemSwapOption",
   propOrder = {"key"}
)
@XmlSeeAlso({HostSystemSwapConfigurationHostLocalSwapOption.class, HostSystemSwapConfigurationDisabledOption.class, HostSystemSwapConfigurationDatastoreOption.class, HostSystemSwapConfigurationHostCacheOption.class})
public class HostSystemSwapConfigurationSystemSwapOption extends DynamicData {
   protected int key;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }
}
