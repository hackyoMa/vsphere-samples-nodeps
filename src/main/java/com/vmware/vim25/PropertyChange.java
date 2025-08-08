package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PropertyChange",
   propOrder = {"name", "op", "val"}
)
public class PropertyChange extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected PropertyChangeOp op;
   protected Object val;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public PropertyChangeOp getOp() {
      return this.op;
   }

   public void setOp(PropertyChangeOp var1) {
      this.op = var1;
   }

   public Object getVal() {
      return this.val;
   }

   public void setVal(Object var1) {
      this.val = var1;
   }
}
