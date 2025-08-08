package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SnapshotFault"
)
@XmlSeeAlso({MemorySnapshotOnIndependentDisk.class, MultipleSnapshotsNotSupported.class, ApplicationQuiesceFault.class, SnapshotDisabled.class, TooManySnapshotLevels.class, SnapshotNoChange.class, SnapshotIncompatibleDeviceInVm.class, FilesystemQuiesceFault.class, SnapshotLocked.class})
public class SnapshotFault extends VimFault {
}
