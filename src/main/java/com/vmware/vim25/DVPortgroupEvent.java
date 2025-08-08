package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortgroupEvent"
)
@XmlSeeAlso({DVPortgroupDestroyedEvent.class, DvpgImportEvent.class, DVPortgroupCreatedEvent.class, DVPortgroupReconfiguredEvent.class, DvpgRestoreEvent.class, DVPortgroupRenamedEvent.class})
public class DVPortgroupEvent extends Event {
}
