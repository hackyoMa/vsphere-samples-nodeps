package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsTrafficFilterConfig",
   propOrder = {"trafficRuleset"}
)
@XmlSeeAlso({DvsTrafficFilterConfigSpec.class})
public class DvsTrafficFilterConfig extends DvsFilterConfig {
   protected DvsTrafficRuleset trafficRuleset;

   public DvsTrafficRuleset getTrafficRuleset() {
      return this.trafficRuleset;
   }

   public void setTrafficRuleset(DvsTrafficRuleset var1) {
      this.trafficRuleset = var1;
   }
}
