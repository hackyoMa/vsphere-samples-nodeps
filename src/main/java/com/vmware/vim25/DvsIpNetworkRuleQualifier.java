package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsIpNetworkRuleQualifier",
   propOrder = {"sourceAddress", "destinationAddress", "protocol", "sourceIpPort", "destinationIpPort", "tcpFlags"}
)
public class DvsIpNetworkRuleQualifier extends DvsNetworkRuleQualifier {
   protected IpAddress sourceAddress;
   protected IpAddress destinationAddress;
   protected IntExpression protocol;
   protected DvsIpPort sourceIpPort;
   protected DvsIpPort destinationIpPort;
   protected IntExpression tcpFlags;

   public IpAddress getSourceAddress() {
      return this.sourceAddress;
   }

   public void setSourceAddress(IpAddress var1) {
      this.sourceAddress = var1;
   }

   public IpAddress getDestinationAddress() {
      return this.destinationAddress;
   }

   public void setDestinationAddress(IpAddress var1) {
      this.destinationAddress = var1;
   }

   public IntExpression getProtocol() {
      return this.protocol;
   }

   public void setProtocol(IntExpression var1) {
      this.protocol = var1;
   }

   public DvsIpPort getSourceIpPort() {
      return this.sourceIpPort;
   }

   public void setSourceIpPort(DvsIpPort var1) {
      this.sourceIpPort = var1;
   }

   public DvsIpPort getDestinationIpPort() {
      return this.destinationIpPort;
   }

   public void setDestinationIpPort(DvsIpPort var1) {
      this.destinationIpPort = var1;
   }

   public IntExpression getTcpFlags() {
      return this.tcpFlags;
   }

   public void setTcpFlags(IntExpression var1) {
      this.tcpFlags = var1;
   }
}
