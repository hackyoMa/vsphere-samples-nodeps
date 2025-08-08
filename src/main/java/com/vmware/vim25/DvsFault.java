package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsFault"
)
@XmlSeeAlso({VspanSameSessionPortConflict.class, CollectorAddressUnset.class, VspanPortMoveFault.class, DvsOperationBulkFault.class, BackupBlobReadFailure.class, DvsScopeViolated.class, RollbackFailure.class, SwitchNotInUpgradeMode.class, VspanPortConflict.class, VspanPortgroupPromiscChangeFault.class, ImportOperationBulkFault.class, SwitchIpUnset.class, VspanPortgroupTypeChangeFault.class, ConflictingConfiguration.class, VspanPortPromiscChangeFault.class, ImportHostAddFailure.class, VspanDestPortConflict.class, DvsApplyOperationFault.class, BackupBlobWriteFailure.class, InvalidIpfixConfig.class, DvsNotAuthorized.class, VspanPromiscuousPortNotSupported.class})
public class DvsFault extends VimFault {
}
