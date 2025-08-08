package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientStandbyResource"
)
@XmlSeeAlso({InsufficientStandbyCpuResource.class, InsufficientStandbyMemoryResource.class})
public class InsufficientStandbyResource extends InsufficientResourcesFault {
}
