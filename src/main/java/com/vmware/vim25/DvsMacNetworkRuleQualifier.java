package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsMacNetworkRuleQualifier",
   propOrder = {"sourceAddress", "destinationAddress", "protocol", "vlanId"}
)
public class DvsMacNetworkRuleQualifier extends DvsNetworkRuleQualifier {
   protected MacAddress sourceAddress;
   protected MacAddress destinationAddress;
   protected IntExpression protocol;
   protected IntExpression vlanId;

   public MacAddress getSourceAddress() {
      return this.sourceAddress;
   }

   public void setSourceAddress(MacAddress var1) {
      this.sourceAddress = var1;
   }

   public MacAddress getDestinationAddress() {
      return this.destinationAddress;
   }

   public void setDestinationAddress(MacAddress var1) {
      this.destinationAddress = var1;
   }

   public IntExpression getProtocol() {
      return this.protocol;
   }

   public void setProtocol(IntExpression var1) {
      this.protocol = var1;
   }

   public IntExpression getVlanId() {
      return this.vlanId;
   }

   public void setVlanId(IntExpression var1) {
      this.vlanId = var1;
   }
}
