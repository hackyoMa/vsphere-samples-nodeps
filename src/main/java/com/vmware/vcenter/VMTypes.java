package com.vmware.vcenter;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vcenter.vm.GuestOS;
import com.vmware.vcenter.vm.HardwareTypes;
import com.vmware.vcenter.vm.PowerTypes;
import com.vmware.vcenter.vm.hardware.BootTypes;
import com.vmware.vcenter.vm.hardware.CdromTypes;
import com.vmware.vcenter.vm.hardware.CpuTypes;
import com.vmware.vcenter.vm.hardware.DiskTypes;
import com.vmware.vcenter.vm.hardware.EthernetTypes;
import com.vmware.vcenter.vm.hardware.FloppyTypes;
import com.vmware.vcenter.vm.hardware.MemoryTypes;
import com.vmware.vcenter.vm.hardware.ParallelTypes;
import com.vmware.vcenter.vm.hardware.SerialTypes;
import com.vmware.vcenter.vm.hardware.adapter.SataTypes;
import com.vmware.vcenter.vm.hardware.adapter.ScsiTypes;
import com.vmware.vcenter.vm.hardware.boot.DeviceTypes;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface VMTypes {
   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String vm;
      private String name;
      private PowerTypes.State powerState;
      private Long cpuCount;
      private Long memorySizeMiB;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getVm() {
         return this.vm;
      }

      public void setVm(String vm) {
         this.vm = vm;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public PowerTypes.State getPowerState() {
         return this.powerState;
      }

      public void setPowerState(PowerTypes.State powerState) {
         this.powerState = powerState;
      }

      public Long getCpuCount() {
         return this.cpuCount;
      }

      public void setCpuCount(Long cpuCount) {
         this.cpuCount = cpuCount;
      }

      public Long getMemorySizeMiB() {
         return this.memorySizeMiB;
      }

      public void setMemorySizeMiB(Long memorySizeMiB) {
         this.memorySizeMiB = memorySizeMiB;
      }

      public StructType _getType() {
         return VMDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("vm", BindingsUtil.toDataValue(this.vm, this._getType().getField("vm")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("power_state", BindingsUtil.toDataValue(this.powerState, this._getType().getField("power_state")));
         structValue.setField("cpu_count", BindingsUtil.toDataValue(this.cpuCount, this._getType().getField("cpu_count")));
         structValue.setField("memory_size_MiB", BindingsUtil.toDataValue(this.memorySizeMiB, this._getType().getField("memory_size_MiB")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return VMDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.Summary _newInstance(StructValue structValue) {
         return new VMTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.summary.getName());
      }

      public static final class Builder {
         private String vm;
         private String name;
         private PowerTypes.State powerState;
         private Long cpuCount;
         private Long memorySizeMiB;

         public Builder(String vm, String name, PowerTypes.State powerState) {
            this.vm = vm;
            this.name = name;
            this.powerState = powerState;
         }

         public VMTypes.Summary.Builder setCpuCount(Long cpuCount) {
            this.cpuCount = cpuCount;
            return this;
         }

         public VMTypes.Summary.Builder setMemorySizeMiB(Long memorySizeMiB) {
            this.memorySizeMiB = memorySizeMiB;
            return this;
         }

         public VMTypes.Summary build() {
            VMTypes.Summary result = new VMTypes.Summary();
            result.setVm(this.vm);
            result.setName(this.name);
            result.setPowerState(this.powerState);
            result.setCpuCount(this.cpuCount);
            result.setMemorySizeMiB(this.memorySizeMiB);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> vms;
      private Set<String> names;
      private Set<String> folders;
      private Set<String> datacenters;
      private Set<String> hosts;
      private Set<String> clusters;
      private Set<String> resourcePools;
      private Set<PowerTypes.State> powerStates;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getVms() {
         return this.vms;
      }

      public void setVms(Set<String> vms) {
         this.vms = vms;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public Set<String> getFolders() {
         return this.folders;
      }

      public void setFolders(Set<String> folders) {
         this.folders = folders;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public Set<String> getHosts() {
         return this.hosts;
      }

      public void setHosts(Set<String> hosts) {
         this.hosts = hosts;
      }

      public Set<String> getClusters() {
         return this.clusters;
      }

      public void setClusters(Set<String> clusters) {
         this.clusters = clusters;
      }

      public Set<String> getResourcePools() {
         return this.resourcePools;
      }

      public void setResourcePools(Set<String> resourcePools) {
         this.resourcePools = resourcePools;
      }

      public Set<PowerTypes.State> getPowerStates() {
         return this.powerStates;
      }

      public void setPowerStates(Set<PowerTypes.State> powerStates) {
         this.powerStates = powerStates;
      }

      public StructType _getType() {
         return VMDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("vms", BindingsUtil.toDataValue(this.vms, this._getType().getField("vms")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
         structValue.setField("hosts", BindingsUtil.toDataValue(this.hosts, this._getType().getField("hosts")));
         structValue.setField("clusters", BindingsUtil.toDataValue(this.clusters, this._getType().getField("clusters")));
         structValue.setField("resource_pools", BindingsUtil.toDataValue(this.resourcePools, this._getType().getField("resource_pools")));
         structValue.setField("power_states", BindingsUtil.toDataValue(this.powerStates, this._getType().getField("power_states")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return VMDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.FilterSpec _newInstance(StructValue structValue) {
         return new VMTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> vms;
         private Set<String> names;
         private Set<String> folders;
         private Set<String> datacenters;
         private Set<String> hosts;
         private Set<String> clusters;
         private Set<String> resourcePools;
         private Set<PowerTypes.State> powerStates;

         public VMTypes.FilterSpec.Builder setVms(Set<String> vms) {
            this.vms = vms;
            return this;
         }

         public VMTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public VMTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public VMTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public VMTypes.FilterSpec.Builder setHosts(Set<String> hosts) {
            this.hosts = hosts;
            return this;
         }

         public VMTypes.FilterSpec.Builder setClusters(Set<String> clusters) {
            this.clusters = clusters;
            return this;
         }

         public VMTypes.FilterSpec.Builder setResourcePools(Set<String> resourcePools) {
            this.resourcePools = resourcePools;
            return this;
         }

         public VMTypes.FilterSpec.Builder setPowerStates(Set<PowerTypes.State> powerStates) {
            this.powerStates = powerStates;
            return this;
         }

         public VMTypes.FilterSpec build() {
            VMTypes.FilterSpec result = new VMTypes.FilterSpec();
            result.setVms(this.vms);
            result.setNames(this.names);
            result.setFolders(this.folders);
            result.setDatacenters(this.datacenters);
            result.setHosts(this.hosts);
            result.setClusters(this.clusters);
            result.setResourcePools(this.resourcePools);
            result.setPowerStates(this.powerStates);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private GuestOS guestOS;
      private String name;
      private PowerTypes.State powerState;
      private HardwareTypes.Info hardware;
      private BootTypes.Info boot;
      private List<DeviceTypes.Entry> bootDevices;
      private CpuTypes.Info cpu;
      private MemoryTypes.Info memory;
      private Map<String, DiskTypes.Info> disks;
      private Map<String, EthernetTypes.Info> nics;
      private Map<String, CdromTypes.Info> cdroms;
      private Map<String, FloppyTypes.Info> floppies;
      private Map<String, ParallelTypes.Info> parallelPorts;
      private Map<String, SerialTypes.Info> serialPorts;
      private Map<String, SataTypes.Info> sataAdapters;
      private Map<String, ScsiTypes.Info> scsiAdapters;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public GuestOS getGuestOS() {
         return this.guestOS;
      }

      public void setGuestOS(GuestOS guestOS) {
         this.guestOS = guestOS;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public PowerTypes.State getPowerState() {
         return this.powerState;
      }

      public void setPowerState(PowerTypes.State powerState) {
         this.powerState = powerState;
      }

      public HardwareTypes.Info getHardware() {
         return this.hardware;
      }

      public void setHardware(HardwareTypes.Info hardware) {
         this.hardware = hardware;
      }

      public BootTypes.Info getBoot() {
         return this.boot;
      }

      public void setBoot(BootTypes.Info boot) {
         this.boot = boot;
      }

      public List<DeviceTypes.Entry> getBootDevices() {
         return this.bootDevices;
      }

      public void setBootDevices(List<DeviceTypes.Entry> bootDevices) {
         this.bootDevices = bootDevices;
      }

      public CpuTypes.Info getCpu() {
         return this.cpu;
      }

      public void setCpu(CpuTypes.Info cpu) {
         this.cpu = cpu;
      }

      public MemoryTypes.Info getMemory() {
         return this.memory;
      }

      public void setMemory(MemoryTypes.Info memory) {
         this.memory = memory;
      }

      public Map<String, DiskTypes.Info> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, DiskTypes.Info> disks) {
         this.disks = disks;
      }

      public Map<String, EthernetTypes.Info> getNics() {
         return this.nics;
      }

      public void setNics(Map<String, EthernetTypes.Info> nics) {
         this.nics = nics;
      }

      public Map<String, CdromTypes.Info> getCdroms() {
         return this.cdroms;
      }

      public void setCdroms(Map<String, CdromTypes.Info> cdroms) {
         this.cdroms = cdroms;
      }

      public Map<String, FloppyTypes.Info> getFloppies() {
         return this.floppies;
      }

      public void setFloppies(Map<String, FloppyTypes.Info> floppies) {
         this.floppies = floppies;
      }

      public Map<String, ParallelTypes.Info> getParallelPorts() {
         return this.parallelPorts;
      }

      public void setParallelPorts(Map<String, ParallelTypes.Info> parallelPorts) {
         this.parallelPorts = parallelPorts;
      }

      public Map<String, SerialTypes.Info> getSerialPorts() {
         return this.serialPorts;
      }

      public void setSerialPorts(Map<String, SerialTypes.Info> serialPorts) {
         this.serialPorts = serialPorts;
      }

      public Map<String, SataTypes.Info> getSataAdapters() {
         return this.sataAdapters;
      }

      public void setSataAdapters(Map<String, SataTypes.Info> sataAdapters) {
         this.sataAdapters = sataAdapters;
      }

      public Map<String, ScsiTypes.Info> getScsiAdapters() {
         return this.scsiAdapters;
      }

      public void setScsiAdapters(Map<String, ScsiTypes.Info> scsiAdapters) {
         this.scsiAdapters = scsiAdapters;
      }

      public StructType _getType() {
         return VMDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("guest_OS", BindingsUtil.toDataValue(this.guestOS, this._getType().getField("guest_OS")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("power_state", BindingsUtil.toDataValue(this.powerState, this._getType().getField("power_state")));
         structValue.setField("hardware", BindingsUtil.toDataValue(this.hardware, this._getType().getField("hardware")));
         structValue.setField("boot", BindingsUtil.toDataValue(this.boot, this._getType().getField("boot")));
         structValue.setField("boot_devices", BindingsUtil.toDataValue(this.bootDevices, this._getType().getField("boot_devices")));
         structValue.setField("cpu", BindingsUtil.toDataValue(this.cpu, this._getType().getField("cpu")));
         structValue.setField("memory", BindingsUtil.toDataValue(this.memory, this._getType().getField("memory")));
         structValue.setField("disks", BindingsUtil.toDataValue(this.disks, this._getType().getField("disks")));
         structValue.setField("nics", BindingsUtil.toDataValue(this.nics, this._getType().getField("nics")));
         structValue.setField("cdroms", BindingsUtil.toDataValue(this.cdroms, this._getType().getField("cdroms")));
         structValue.setField("floppies", BindingsUtil.toDataValue(this.floppies, this._getType().getField("floppies")));
         structValue.setField("parallel_ports", BindingsUtil.toDataValue(this.parallelPorts, this._getType().getField("parallel_ports")));
         structValue.setField("serial_ports", BindingsUtil.toDataValue(this.serialPorts, this._getType().getField("serial_ports")));
         structValue.setField("sata_adapters", BindingsUtil.toDataValue(this.sataAdapters, this._getType().getField("sata_adapters")));
         structValue.setField("scsi_adapters", BindingsUtil.toDataValue(this.scsiAdapters, this._getType().getField("scsi_adapters")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return VMDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.Info _newInstance(StructValue structValue) {
         return new VMTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.info.getName());
      }

      public static final class Builder {
         private GuestOS guestOS;
         private String name;
         private PowerTypes.State powerState;
         private HardwareTypes.Info hardware;
         private BootTypes.Info boot;
         private List<DeviceTypes.Entry> bootDevices;
         private CpuTypes.Info cpu;
         private MemoryTypes.Info memory;
         private Map<String, DiskTypes.Info> disks;
         private Map<String, EthernetTypes.Info> nics;
         private Map<String, CdromTypes.Info> cdroms;
         private Map<String, FloppyTypes.Info> floppies;
         private Map<String, ParallelTypes.Info> parallelPorts;
         private Map<String, SerialTypes.Info> serialPorts;
         private Map<String, SataTypes.Info> sataAdapters;
         private Map<String, ScsiTypes.Info> scsiAdapters;

         public Builder(GuestOS guestOS, String name, PowerTypes.State powerState, HardwareTypes.Info hardware, BootTypes.Info boot, List<DeviceTypes.Entry> bootDevices, CpuTypes.Info cpu, MemoryTypes.Info memory, Map<String, DiskTypes.Info> disks, Map<String, EthernetTypes.Info> nics, Map<String, CdromTypes.Info> cdroms, Map<String, FloppyTypes.Info> floppies, Map<String, ParallelTypes.Info> parallelPorts, Map<String, SerialTypes.Info> serialPorts, Map<String, SataTypes.Info> sataAdapters, Map<String, ScsiTypes.Info> scsiAdapters) {
            this.guestOS = guestOS;
            this.name = name;
            this.powerState = powerState;
            this.hardware = hardware;
            this.boot = boot;
            this.bootDevices = bootDevices;
            this.cpu = cpu;
            this.memory = memory;
            this.disks = disks;
            this.nics = nics;
            this.cdroms = cdroms;
            this.floppies = floppies;
            this.parallelPorts = parallelPorts;
            this.serialPorts = serialPorts;
            this.sataAdapters = sataAdapters;
            this.scsiAdapters = scsiAdapters;
         }

         public VMTypes.Info build() {
            VMTypes.Info result = new VMTypes.Info();
            result.setGuestOS(this.guestOS);
            result.setName(this.name);
            result.setPowerState(this.powerState);
            result.setHardware(this.hardware);
            result.setBoot(this.boot);
            result.setBootDevices(this.bootDevices);
            result.setCpu(this.cpu);
            result.setMemory(this.memory);
            result.setDisks(this.disks);
            result.setNics(this.nics);
            result.setCdroms(this.cdroms);
            result.setFloppies(this.floppies);
            result.setParallelPorts(this.parallelPorts);
            result.setSerialPorts(this.serialPorts);
            result.setSataAdapters(this.sataAdapters);
            result.setScsiAdapters(this.scsiAdapters);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private GuestOS guestOS;
      private String name;
      private VMTypes.PlacementSpec placement;
      private HardwareTypes.Version hardwareVersion;
      private BootTypes.CreateSpec boot;
      private List<DeviceTypes.EntryCreateSpec> bootDevices;
      private CpuTypes.UpdateSpec cpu;
      private MemoryTypes.UpdateSpec memory;
      private List<DiskTypes.CreateSpec> disks;
      private List<EthernetTypes.CreateSpec> nics;
      private List<CdromTypes.CreateSpec> cdroms;
      private List<FloppyTypes.CreateSpec> floppies;
      private List<ParallelTypes.CreateSpec> parallelPorts;
      private List<SerialTypes.CreateSpec> serialPorts;
      private List<SataTypes.CreateSpec> sataAdapters;
      private List<ScsiTypes.CreateSpec> scsiAdapters;
      private VMTypes.StoragePolicySpec storagePolicy;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public GuestOS getGuestOS() {
         return this.guestOS;
      }

      public void setGuestOS(GuestOS guestOS) {
         this.guestOS = guestOS;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public VMTypes.PlacementSpec getPlacement() {
         return this.placement;
      }

      public void setPlacement(VMTypes.PlacementSpec placement) {
         this.placement = placement;
      }

      public HardwareTypes.Version getHardwareVersion() {
         return this.hardwareVersion;
      }

      public void setHardwareVersion(HardwareTypes.Version hardwareVersion) {
         this.hardwareVersion = hardwareVersion;
      }

      public BootTypes.CreateSpec getBoot() {
         return this.boot;
      }

      public void setBoot(BootTypes.CreateSpec boot) {
         this.boot = boot;
      }

      public List<DeviceTypes.EntryCreateSpec> getBootDevices() {
         return this.bootDevices;
      }

      public void setBootDevices(List<DeviceTypes.EntryCreateSpec> bootDevices) {
         this.bootDevices = bootDevices;
      }

      public CpuTypes.UpdateSpec getCpu() {
         return this.cpu;
      }

      public void setCpu(CpuTypes.UpdateSpec cpu) {
         this.cpu = cpu;
      }

      public MemoryTypes.UpdateSpec getMemory() {
         return this.memory;
      }

      public void setMemory(MemoryTypes.UpdateSpec memory) {
         this.memory = memory;
      }

      public List<DiskTypes.CreateSpec> getDisks() {
         return this.disks;
      }

      public void setDisks(List<DiskTypes.CreateSpec> disks) {
         this.disks = disks;
      }

      public List<EthernetTypes.CreateSpec> getNics() {
         return this.nics;
      }

      public void setNics(List<EthernetTypes.CreateSpec> nics) {
         this.nics = nics;
      }

      public List<CdromTypes.CreateSpec> getCdroms() {
         return this.cdroms;
      }

      public void setCdroms(List<CdromTypes.CreateSpec> cdroms) {
         this.cdroms = cdroms;
      }

      public List<FloppyTypes.CreateSpec> getFloppies() {
         return this.floppies;
      }

      public void setFloppies(List<FloppyTypes.CreateSpec> floppies) {
         this.floppies = floppies;
      }

      public List<ParallelTypes.CreateSpec> getParallelPorts() {
         return this.parallelPorts;
      }

      public void setParallelPorts(List<ParallelTypes.CreateSpec> parallelPorts) {
         this.parallelPorts = parallelPorts;
      }

      public List<SerialTypes.CreateSpec> getSerialPorts() {
         return this.serialPorts;
      }

      public void setSerialPorts(List<SerialTypes.CreateSpec> serialPorts) {
         this.serialPorts = serialPorts;
      }

      public List<SataTypes.CreateSpec> getSataAdapters() {
         return this.sataAdapters;
      }

      public void setSataAdapters(List<SataTypes.CreateSpec> sataAdapters) {
         this.sataAdapters = sataAdapters;
      }

      public List<ScsiTypes.CreateSpec> getScsiAdapters() {
         return this.scsiAdapters;
      }

      public void setScsiAdapters(List<ScsiTypes.CreateSpec> scsiAdapters) {
         this.scsiAdapters = scsiAdapters;
      }

      public VMTypes.StoragePolicySpec getStoragePolicy() {
         return this.storagePolicy;
      }

      public void setStoragePolicy(VMTypes.StoragePolicySpec storagePolicy) {
         this.storagePolicy = storagePolicy;
      }

      public StructType _getType() {
         return VMDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("guest_OS", BindingsUtil.toDataValue(this.guestOS, this._getType().getField("guest_OS")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("placement", BindingsUtil.toDataValue(this.placement, this._getType().getField("placement")));
         structValue.setField("hardware_version", BindingsUtil.toDataValue(this.hardwareVersion, this._getType().getField("hardware_version")));
         structValue.setField("boot", BindingsUtil.toDataValue(this.boot, this._getType().getField("boot")));
         structValue.setField("boot_devices", BindingsUtil.toDataValue(this.bootDevices, this._getType().getField("boot_devices")));
         structValue.setField("cpu", BindingsUtil.toDataValue(this.cpu, this._getType().getField("cpu")));
         structValue.setField("memory", BindingsUtil.toDataValue(this.memory, this._getType().getField("memory")));
         structValue.setField("disks", BindingsUtil.toDataValue(this.disks, this._getType().getField("disks")));
         structValue.setField("nics", BindingsUtil.toDataValue(this.nics, this._getType().getField("nics")));
         structValue.setField("cdroms", BindingsUtil.toDataValue(this.cdroms, this._getType().getField("cdroms")));
         structValue.setField("floppies", BindingsUtil.toDataValue(this.floppies, this._getType().getField("floppies")));
         structValue.setField("parallel_ports", BindingsUtil.toDataValue(this.parallelPorts, this._getType().getField("parallel_ports")));
         structValue.setField("serial_ports", BindingsUtil.toDataValue(this.serialPorts, this._getType().getField("serial_ports")));
         structValue.setField("sata_adapters", BindingsUtil.toDataValue(this.sataAdapters, this._getType().getField("sata_adapters")));
         structValue.setField("scsi_adapters", BindingsUtil.toDataValue(this.scsiAdapters, this._getType().getField("scsi_adapters")));
         structValue.setField("storage_policy", BindingsUtil.toDataValue(this.storagePolicy, this._getType().getField("storage_policy")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return VMDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.CreateSpec _newInstance(StructValue structValue) {
         return new VMTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private GuestOS guestOS;
         private String name;
         private VMTypes.PlacementSpec placement;
         private HardwareTypes.Version hardwareVersion;
         private BootTypes.CreateSpec boot;
         private List<DeviceTypes.EntryCreateSpec> bootDevices;
         private CpuTypes.UpdateSpec cpu;
         private MemoryTypes.UpdateSpec memory;
         private List<DiskTypes.CreateSpec> disks;
         private List<EthernetTypes.CreateSpec> nics;
         private List<CdromTypes.CreateSpec> cdroms;
         private List<FloppyTypes.CreateSpec> floppies;
         private List<ParallelTypes.CreateSpec> parallelPorts;
         private List<SerialTypes.CreateSpec> serialPorts;
         private List<SataTypes.CreateSpec> sataAdapters;
         private List<ScsiTypes.CreateSpec> scsiAdapters;
         private VMTypes.StoragePolicySpec storagePolicy;

         public Builder(GuestOS guestOS) {
            this.guestOS = guestOS;
         }

         public VMTypes.CreateSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public VMTypes.CreateSpec.Builder setPlacement(VMTypes.PlacementSpec placement) {
            this.placement = placement;
            return this;
         }

         public VMTypes.CreateSpec.Builder setHardwareVersion(HardwareTypes.Version hardwareVersion) {
            this.hardwareVersion = hardwareVersion;
            return this;
         }

         public VMTypes.CreateSpec.Builder setBoot(BootTypes.CreateSpec boot) {
            this.boot = boot;
            return this;
         }

         public VMTypes.CreateSpec.Builder setBootDevices(List<DeviceTypes.EntryCreateSpec> bootDevices) {
            this.bootDevices = bootDevices;
            return this;
         }

         public VMTypes.CreateSpec.Builder setCpu(CpuTypes.UpdateSpec cpu) {
            this.cpu = cpu;
            return this;
         }

         public VMTypes.CreateSpec.Builder setMemory(MemoryTypes.UpdateSpec memory) {
            this.memory = memory;
            return this;
         }

         public VMTypes.CreateSpec.Builder setDisks(List<DiskTypes.CreateSpec> disks) {
            this.disks = disks;
            return this;
         }

         public VMTypes.CreateSpec.Builder setNics(List<EthernetTypes.CreateSpec> nics) {
            this.nics = nics;
            return this;
         }

         public VMTypes.CreateSpec.Builder setCdroms(List<CdromTypes.CreateSpec> cdroms) {
            this.cdroms = cdroms;
            return this;
         }

         public VMTypes.CreateSpec.Builder setFloppies(List<FloppyTypes.CreateSpec> floppies) {
            this.floppies = floppies;
            return this;
         }

         public VMTypes.CreateSpec.Builder setParallelPorts(List<ParallelTypes.CreateSpec> parallelPorts) {
            this.parallelPorts = parallelPorts;
            return this;
         }

         public VMTypes.CreateSpec.Builder setSerialPorts(List<SerialTypes.CreateSpec> serialPorts) {
            this.serialPorts = serialPorts;
            return this;
         }

         public VMTypes.CreateSpec.Builder setSataAdapters(List<SataTypes.CreateSpec> sataAdapters) {
            this.sataAdapters = sataAdapters;
            return this;
         }

         public VMTypes.CreateSpec.Builder setScsiAdapters(List<ScsiTypes.CreateSpec> scsiAdapters) {
            this.scsiAdapters = scsiAdapters;
            return this;
         }

         public VMTypes.CreateSpec.Builder setStoragePolicy(VMTypes.StoragePolicySpec storagePolicy) {
            this.storagePolicy = storagePolicy;
            return this;
         }

         public VMTypes.CreateSpec build() {
            VMTypes.CreateSpec result = new VMTypes.CreateSpec();
            result.setGuestOS(this.guestOS);
            result.setName(this.name);
            result.setPlacement(this.placement);
            result.setHardwareVersion(this.hardwareVersion);
            result.setBoot(this.boot);
            result.setBootDevices(this.bootDevices);
            result.setCpu(this.cpu);
            result.setMemory(this.memory);
            result.setDisks(this.disks);
            result.setNics(this.nics);
            result.setCdroms(this.cdroms);
            result.setFloppies(this.floppies);
            result.setParallelPorts(this.parallelPorts);
            result.setSerialPorts(this.serialPorts);
            result.setSataAdapters(this.sataAdapters);
            result.setScsiAdapters(this.scsiAdapters);
            result.setStoragePolicy(this.storagePolicy);
            return result;
         }
      }
   }

   public static final class StoragePolicySpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public StoragePolicySpec() {
         this(createEmptyStructValue());
      }

      protected StoragePolicySpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return VMDefinitions.storagePolicySpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("policy", BindingsUtil.toDataValue(this.policy, this._getType().getField("policy")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return VMDefinitions.storagePolicySpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.StoragePolicySpec _newInstance(StructValue structValue) {
         return new VMTypes.StoragePolicySpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.storagePolicySpec.getName());
      }

      public static final class Builder {
         private String policy;

         public Builder(String policy) {
            this.policy = policy;
         }

         public VMTypes.StoragePolicySpec build() {
            VMTypes.StoragePolicySpec result = new VMTypes.StoragePolicySpec();
            result.setPolicy(this.policy);
            return result;
         }
      }
   }

   public static final class PlacementSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String folder;
      private String resourcePool;
      private String host;
      private String cluster;
      private String datastore;
      protected final StructValue __dynamicStructureFields;

      public PlacementSpec() {
         this(createEmptyStructValue());
      }

      protected PlacementSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFolder() {
         return this.folder;
      }

      public void setFolder(String folder) {
         this.folder = folder;
      }

      public String getResourcePool() {
         return this.resourcePool;
      }

      public void setResourcePool(String resourcePool) {
         this.resourcePool = resourcePool;
      }

      public String getHost() {
         return this.host;
      }

      public void setHost(String host) {
         this.host = host;
      }

      public String getCluster() {
         return this.cluster;
      }

      public void setCluster(String cluster) {
         this.cluster = cluster;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public StructType _getType() {
         return VMDefinitions.placementSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("folder", BindingsUtil.toDataValue(this.folder, this._getType().getField("folder")));
         structValue.setField("resource_pool", BindingsUtil.toDataValue(this.resourcePool, this._getType().getField("resource_pool")));
         structValue.setField("host", BindingsUtil.toDataValue(this.host, this._getType().getField("host")));
         structValue.setField("cluster", BindingsUtil.toDataValue(this.cluster, this._getType().getField("cluster")));
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
      }

      public void _validate() {
         this._getType().validate(this._getDataValue());
      }

      public boolean equals(Object obj) {
         return BindingsUtil.areEqual(this, obj);
      }

      public int hashCode() {
         return BindingsUtil.computeHashCode(this);
      }

      public String toString() {
         return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
      }

      public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
         return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
      }

      public <T extends Structure> T _convertTo(Class<T> clazz) {
         return BindingsUtil.convertTo(this, clazz);
      }

      public void _setDynamicField(String fieldName, DataValue fieldValue) {
         if (this._getType().getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure contains static field with name " + fieldName);
         } else {
            this.__dynamicStructureFields.setField(fieldName, fieldValue);
         }
      }

      public DataValue _getDynamicField(String fieldName) {
         if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
            throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
         } else {
            return this.__dynamicStructureFields.getField(fieldName);
         }
      }

      public Set<String> _getDynamicFieldNames() {
         return this.__dynamicStructureFields.getFieldNames();
      }

      public static StructType _getClassType() {
         return VMDefinitions.placementSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.PlacementSpec _newInstance(StructValue structValue) {
         return new VMTypes.PlacementSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.placementSpec.getName());
      }

      public static final class Builder {
         private String folder;
         private String resourcePool;
         private String host;
         private String cluster;
         private String datastore;

         public VMTypes.PlacementSpec.Builder setFolder(String folder) {
            this.folder = folder;
            return this;
         }

         public VMTypes.PlacementSpec.Builder setResourcePool(String resourcePool) {
            this.resourcePool = resourcePool;
            return this;
         }

         public VMTypes.PlacementSpec.Builder setHost(String host) {
            this.host = host;
            return this;
         }

         public VMTypes.PlacementSpec.Builder setCluster(String cluster) {
            this.cluster = cluster;
            return this;
         }

         public VMTypes.PlacementSpec.Builder setDatastore(String datastore) {
            this.datastore = datastore;
            return this;
         }

         public VMTypes.PlacementSpec build() {
            VMTypes.PlacementSpec result = new VMTypes.PlacementSpec();
            result.setFolder(this.folder);
            result.setResourcePool(this.resourcePool);
            result.setHost(this.host);
            result.setCluster(this.cluster);
            result.setDatastore(this.datastore);
            return result;
         }
      }
   }
}
