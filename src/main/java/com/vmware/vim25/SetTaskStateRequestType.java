package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SetTaskStateRequestType",
   propOrder = {"_this", "state", "result", "fault"}
)
public class SetTaskStateRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected TaskInfoState state;
   protected Object result;
   protected LocalizedMethodFault fault;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public TaskInfoState getState() {
      return this.state;
   }

   public void setState(TaskInfoState var1) {
      this.state = var1;
   }

   public Object getResult() {
      return this.result;
   }

   public void setResult(Object var1) {
      this.result = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
