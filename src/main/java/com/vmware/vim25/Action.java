package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "Action"
)
@XmlSeeAlso({SendEmailAction.class, CreateTaskAction.class, MethodAction.class, SendSNMPAction.class, RunScriptAction.class})
public class Action extends DynamicData {
}
