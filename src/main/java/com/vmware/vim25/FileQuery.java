package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FileQuery"
)
@XmlSeeAlso({VmNvramFileQuery.class, FolderFileQuery.class, VmLogFileQuery.class, VmDiskFileQuery.class, IsoImageFileQuery.class, VmSnapshotFileQuery.class, VmConfigFileQuery.class, FloppyImageFileQuery.class})
public class FileQuery extends DynamicData {
}
