package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppIPAssignmentInfo",
   propOrder = {"supportedAllocationScheme", "ipAllocationPolicy", "supportedIpProtocol", "ipProtocol"}
)
public class VAppIPAssignmentInfo extends DynamicData {
   protected List<String> supportedAllocationScheme;
   protected String ipAllocationPolicy;
   protected List<String> supportedIpProtocol;
   protected String ipProtocol;

   public List<String> getSupportedAllocationScheme() {
      if (this.supportedAllocationScheme == null) {
         this.supportedAllocationScheme = new ArrayList();
      }

      return this.supportedAllocationScheme;
   }

   public String getIpAllocationPolicy() {
      return this.ipAllocationPolicy;
   }

   public void setIpAllocationPolicy(String var1) {
      this.ipAllocationPolicy = var1;
   }

   public List<String> getSupportedIpProtocol() {
      if (this.supportedIpProtocol == null) {
         this.supportedIpProtocol = new ArrayList();
      }

      return this.supportedIpProtocol;
   }

   public String getIpProtocol() {
      return this.ipProtocol;
   }

   public void setIpProtocol(String var1) {
      this.ipProtocol = var1;
   }
}
