package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsNetworkRuleAction"
)
@XmlSeeAlso({DvsDropNetworkRuleAction.class, DvsAcceptNetworkRuleAction.class, DvsRateLimitNetworkRuleAction.class, DvsPuntNetworkRuleAction.class, DvsLogNetworkRuleAction.class, DvsCopyNetworkRuleAction.class, DvsUpdateTagNetworkRuleAction.class, DvsGreEncapNetworkRuleAction.class, DvsMacRewriteNetworkRuleAction.class})
public class DvsNetworkRuleAction extends DynamicData {
}
