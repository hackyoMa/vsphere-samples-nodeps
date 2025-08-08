package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsSystemTrafficNetworkRuleQualifier",
   propOrder = {"typeOfSystemTraffic"}
)
public class DvsSystemTrafficNetworkRuleQualifier extends DvsNetworkRuleQualifier {
   protected StringExpression typeOfSystemTraffic;

   public StringExpression getTypeOfSystemTraffic() {
      return this.typeOfSystemTraffic;
   }

   public void setTypeOfSystemTraffic(StringExpression var1) {
      this.typeOfSystemTraffic = var1;
   }
}
