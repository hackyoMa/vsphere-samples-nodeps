package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsNetworkRuleQualifier",
   propOrder = {"key"}
)
@XmlSeeAlso({DvsMacNetworkRuleQualifier.class, DvsSystemTrafficNetworkRuleQualifier.class, DvsIpNetworkRuleQualifier.class})
public class DvsNetworkRuleQualifier extends DynamicData {
   protected String key;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }
}
