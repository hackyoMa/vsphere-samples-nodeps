package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FindAllByDnsNameRequestType",
   propOrder = {"_this", "datacenter", "dnsName", "vmSearch"}
)
public class FindAllByDnsNameRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference datacenter;
   @XmlElement(
      required = true
   )
   protected String dnsName;
   protected boolean vmSearch;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(ManagedObjectReference var1) {
      this.datacenter = var1;
   }

   public String getDnsName() {
      return this.dnsName;
   }

   public void setDnsName(String var1) {
      this.dnsName = var1;
   }

   public boolean isVmSearch() {
      return this.vmSearch;
   }

   public void setVmSearch(boolean var1) {
      this.vmSearch = var1;
   }
}
