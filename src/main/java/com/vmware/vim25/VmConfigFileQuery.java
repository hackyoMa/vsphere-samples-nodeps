package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmConfigFileQuery",
   propOrder = {"filter", "details"}
)
@XmlSeeAlso({TemplateConfigFileQuery.class})
public class VmConfigFileQuery extends FileQuery {
   protected VmConfigFileQueryFilter filter;
   protected VmConfigFileQueryFlags details;

   public VmConfigFileQueryFilter getFilter() {
      return this.filter;
   }

   public void setFilter(VmConfigFileQueryFilter var1) {
      this.filter = var1;
   }

   public VmConfigFileQueryFlags getDetails() {
      return this.details;
   }

   public void setDetails(VmConfigFileQueryFlags var1) {
      this.details = var1;
   }
}
