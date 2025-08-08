package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PermissionEvent",
   propOrder = {"entity", "principal", "group"}
)
@XmlSeeAlso({PermissionUpdatedEvent.class, PermissionRemovedEvent.class, PermissionAddedEvent.class})
public class PermissionEvent extends AuthorizationEvent {
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;
   @XmlElement(
      required = true
   )
   protected String principal;
   protected boolean group;

   public ManagedEntityEventArgument getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedEntityEventArgument var1) {
      this.entity = var1;
   }

   public String getPrincipal() {
      return this.principal;
   }

   public void setPrincipal(String var1) {
      this.principal = var1;
   }

   public boolean isGroup() {
      return this.group;
   }

   public void setGroup(boolean var1) {
      this.group = var1;
   }
}
