package com.vmware.appliance.update.util;

import com.vmware.appliance.LocalAccountsDefinitions;
import com.vmware.appliance.MonitoringDefinitions;
import com.vmware.appliance.NetworkingDefinitions;
import com.vmware.appliance.NtpDefinitions;
import com.vmware.appliance.RecoveryDefinitions;
import com.vmware.appliance.ServicesDefinitions;
import com.vmware.appliance.ShutdownDefinitions;
import com.vmware.appliance.StructDefinitions;
import com.vmware.appliance.UpdateDefinitions;
import com.vmware.appliance.access.ShellDefinitions;
import com.vmware.appliance.logging.ForwardingDefinitions;
import com.vmware.appliance.networking.InterfacesDefinitions;
import com.vmware.appliance.networking.ProxyDefinitions;
import com.vmware.appliance.networking.dns.HostnameDefinitions;
import com.vmware.appliance.networking.dns.ServersDefinitions;
import com.vmware.appliance.networking.interfaces.Ipv4Definitions;
import com.vmware.appliance.networking.interfaces.Ipv6Definitions;
import com.vmware.appliance.system.StorageDefinitions;
import com.vmware.appliance.system.TimeDefinitions;
import com.vmware.appliance.system.VersionDefinitions;
import com.vmware.appliance.update.PendingDefinitions;
import com.vmware.appliance.update.PolicyDefinitions;
import com.vmware.appliance.update.StagedDefinitions;
import com.vmware.vapi.bindings.type.StructType;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.appliance.access.shell.shell_config", ShellDefinitions.shellConfig);
      add(mapping, "com.vmware.appliance.logging.forwarding.config", ForwardingDefinitions.config);
      add(mapping, "com.vmware.appliance.logging.forwarding.connection_status", ForwardingDefinitions.connectionStatus);
      add(mapping, "com.vmware.appliance.networking.proxy.config", ProxyDefinitions.config);
      add(mapping, "com.vmware.appliance.networking.proxy.test_result", ProxyDefinitions.testResult);
      add(mapping, "com.vmware.appliance.networking.interfaces.interface_info", InterfacesDefinitions.interfaceInfo);
      add(mapping, "com.vmware.appliance.notification", StructDefinitions.notification);
      add(mapping, "com.vmware.appliance.notifications", StructDefinitions.notifications);
      add(mapping, "com.vmware.appliance.subtask_info", StructDefinitions.subtaskInfo);
      add(mapping, "com.vmware.appliance.task_info", StructDefinitions.taskInfo);
      add(mapping, "com.vmware.appliance.local_accounts.info", LocalAccountsDefinitions.info);
      add(mapping, "com.vmware.appliance.local_accounts.config", LocalAccountsDefinitions.config);
      add(mapping, "com.vmware.appliance.local_accounts.update_config", LocalAccountsDefinitions.updateConfig);
      add(mapping, "com.vmware.appliance.monitoring.monitored_item_data", MonitoringDefinitions.monitoredItemData);
      add(mapping, "com.vmware.appliance.monitoring.monitored_item_data_request", MonitoringDefinitions.monitoredItemDataRequest);
      add(mapping, "com.vmware.appliance.monitoring.monitored_item", MonitoringDefinitions.monitoredItem);
      add(mapping, "com.vmware.appliance.networking.DNS_info", NetworkingDefinitions.DNSInfo);
      add(mapping, "com.vmware.appliance.networking.info", NetworkingDefinitions.info);
      add(mapping, "com.vmware.appliance.networking.update_spec", NetworkingDefinitions.updateSpec);
      add(mapping, "com.vmware.appliance.ntp.localizable_message", NtpDefinitions.localizableMessage);
      add(mapping, "com.vmware.appliance.ntp.test_run_status", NtpDefinitions.testRunStatus);
      add(mapping, "com.vmware.appliance.recovery.info", RecoveryDefinitions.info);
      add(mapping, "com.vmware.appliance.services.info", ServicesDefinitions.info);
      add(mapping, "com.vmware.appliance.shutdown.shutdown_config", ShutdownDefinitions.shutdownConfig);
      add(mapping, "com.vmware.appliance.update.info", UpdateDefinitions.info);
      add(mapping, "com.vmware.appliance.system.storage.storage_mapping", StorageDefinitions.storageMapping);
      add(mapping, "com.vmware.appliance.system.storage.storage_change", StorageDefinitions.storageChange);
      add(mapping, "com.vmware.appliance.system.time.system_time_struct", TimeDefinitions.systemTimeStruct);
      add(mapping, "com.vmware.appliance.system.version.version_struct", VersionDefinitions.versionStruct);
      add(mapping, "com.vmware.appliance.update.service_info", com.vmware.appliance.update.StructDefinitions.serviceInfo);
      add(mapping, "com.vmware.appliance.update.common_info", com.vmware.appliance.update.StructDefinitions.commonInfo);
      add(mapping, "com.vmware.appliance.update.summary", com.vmware.appliance.update.StructDefinitions.summary);
      add(mapping, "com.vmware.appliance.update.policy.time", PolicyDefinitions.time);
      add(mapping, "com.vmware.appliance.update.policy.info", PolicyDefinitions.info);
      add(mapping, "com.vmware.appliance.update.policy.config", PolicyDefinitions.config);
      add(mapping, "com.vmware.appliance.update.pending.info", PendingDefinitions.info);
      add(mapping, "com.vmware.appliance.update.pending.question", PendingDefinitions.question);
      add(mapping, "com.vmware.appliance.update.pending.precheck_result", PendingDefinitions.precheckResult);
      add(mapping, "com.vmware.appliance.update.staged.info", StagedDefinitions.info);
      add(mapping, "com.vmware.appliance.local_accounts.policy.info", com.vmware.appliance.local_accounts.PolicyDefinitions.info);
      add(mapping, "com.vmware.appliance.networking.interfaces.ipv4.config", Ipv4Definitions.config);
      add(mapping, "com.vmware.appliance.networking.interfaces.ipv4.info", Ipv4Definitions.info);
      add(mapping, "com.vmware.appliance.networking.interfaces.ipv6.address", Ipv6Definitions.address);
      add(mapping, "com.vmware.appliance.networking.interfaces.ipv6.address_info", Ipv6Definitions.addressInfo);
      add(mapping, "com.vmware.appliance.networking.interfaces.ipv6.config", Ipv6Definitions.config);
      add(mapping, "com.vmware.appliance.networking.interfaces.ipv6.info", Ipv6Definitions.info);
      add(mapping, "com.vmware.appliance.networking.dns.hostname.message", HostnameDefinitions.message);
      add(mapping, "com.vmware.appliance.networking.dns.hostname.test_status_info", HostnameDefinitions.testStatusInfo);
      add(mapping, "com.vmware.appliance.networking.dns.servers.DNS_server_config", ServersDefinitions.DNSServerConfig);
      add(mapping, "com.vmware.appliance.networking.dns.servers.message", ServersDefinitions.message);
      add(mapping, "com.vmware.appliance.networking.dns.servers.test_status_info", ServersDefinitions.testStatusInfo);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
