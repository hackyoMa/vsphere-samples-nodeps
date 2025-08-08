package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmDiskFileQuery",
   propOrder = {"filter", "details"}
)
public class VmDiskFileQuery extends FileQuery {
   protected VmDiskFileQueryFilter filter;
   protected VmDiskFileQueryFlags details;

   public VmDiskFileQueryFilter getFilter() {
      return this.filter;
   }

   public void setFilter(VmDiskFileQueryFilter var1) {
      this.filter = var1;
   }

   public VmDiskFileQueryFlags getDetails() {
      return this.details;
   }

   public void setDetails(VmDiskFileQueryFlags var1) {
      this.details = var1;
   }
}
