package vmware.samples.appliance.helpers;

import com.vmware.appliance.NetworkingTypes;
import com.vmware.appliance.networking.InterfacesTypes;
import com.vmware.appliance.networking.ProxyTypes;
import com.vmware.appliance.networking.interfaces.Ipv4Types;
import com.vmware.appliance.networking.interfaces.Ipv6Types;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class NetworkingHelper {
   public static void printNetworkInfo(NetworkingTypes.Info networkInfo) {
      NetworkingTypes.DNSInfo dns = networkInfo.getDns();
      System.out.println("DNS Mode : " + dns.getMode());
      System.out.println("DNS Hostname : " + dns.getHostname());
      System.out.println("DNS Servers : " + dns.getServers());
      System.out.println();
      Map<String, InterfacesTypes.InterfaceInfo> interfaceInfo = networkInfo.getInterfaces();
      Iterator var3 = interfaceInfo.entrySet().iterator();

      while(var3.hasNext()) {
         Entry<String, InterfacesTypes.InterfaceInfo> interfaceEntry = (Entry)var3.next();
         printInterfaceInfo(interfaceEntry);
      }

   }

   public static void printInterfaceInfo(Entry<String, InterfacesTypes.InterfaceInfo> interfaceEntry) {
      System.out.println("--------------------------------");
      System.out.println("Interface information for : " + (String)interfaceEntry.getKey());
      System.out.println("--------------------------------");
      System.out.println("Nic Status : " + ((InterfacesTypes.InterfaceInfo)interfaceEntry.getValue()).getStatus());
      System.out.println("Mac : " + ((InterfacesTypes.InterfaceInfo)interfaceEntry.getValue()).getMac());
      Ipv4Types.Info ipv4Info = ((InterfacesTypes.InterfaceInfo)interfaceEntry.getValue()).getIpv4();
      Ipv6Types.Info ipv6Info = ((InterfacesTypes.InterfaceInfo)interfaceEntry.getValue()).getIpv6();
      System.out.println();
      System.out.println("IPv4 Information:");
      System.out.println("-----------------");
      if (ipv4Info == null) {
         System.out.println("IPv4 information is not available for : " + (String)interfaceEntry.getKey());
      } else {
         printIPv4Info(ipv4Info);
      }

      System.out.println();
      System.out.println("IPv6 Information:");
      System.out.println("-----------------");
      if (ipv6Info == null) {
         System.out.println("IPv6 information is not available for : " + (String)interfaceEntry.getKey());
      } else {
         printIPv6Info(ipv6Info);
      }

   }

   public static void printIPv4Info(Ipv4Types.Info ipv4Info) {
      System.out.println("Is Configurable : " + ipv4Info.getConfigurable());
      System.out.println("IPv4 mode : " + ipv4Info.getMode());
      System.out.println("IPv4 address : " + ipv4Info.getAddress());
      System.out.println("IPv4 Prefix : " + ipv4Info.getPrefix());
      System.out.println("Default Gateway : " + ipv4Info.getDefaultGateway());
   }

   public static void printIPv6Info(Ipv6Types.Info ipv6Info) {
      System.out.println("Is Configurable : " + ipv6Info.getConfigurable());
      System.out.println("Is DHCP : " + ipv6Info.getDhcp());
      System.out.println("Is AutoConf : " + ipv6Info.getAutoconf());
      System.out.println("Default Gateway : " + ipv6Info.getDefaultGateway());
      List<Ipv6Types.AddressInfo> addressInformation = ipv6Info.getAddresses();
      Iterator var2 = addressInformation.iterator();

      while(var2.hasNext()) {
         Ipv6Types.AddressInfo addressInfo = (Ipv6Types.AddressInfo)var2.next();
         System.out.println("Origin : " + addressInfo.getOrigin());
         System.out.println("Status : " + addressInfo.getStatus());
         System.out.println("Address : " + addressInfo.getAddress());
         System.out.println("Prefix : " + addressInfo.getPrefix());
      }

   }

   public static void printProxyDetails(Map<ProxyTypes.Protocol, ProxyTypes.Config> proxyDetails) {
      Iterator var1 = proxyDetails.entrySet().iterator();

      while(var1.hasNext()) {
         Entry<ProxyTypes.Protocol, ProxyTypes.Config> proxy = (Entry)var1.next();
         printProxyDetail(((ProxyTypes.Protocol)proxy.getKey()).name(), (ProxyTypes.Config)proxy.getValue());
      }

   }

   public static void printProxyDetail(String protocol, ProxyTypes.Config proxyConfig) {
      System.out.println("Proxy details for protocol : " + protocol);
      System.out.println("-----------------------------------");
      System.out.println("Is proxy enabled : " + proxyConfig.getEnabled());
      System.out.println("Proxy Server : " + proxyConfig.getServer());
      System.out.println("Proxy port : " + proxyConfig.getPort());
      String username = proxyConfig.getUsername();
      if (username != null) {
         System.out.println("Proxy Username : " + proxyConfig.getUsername());
         System.out.println("Proxy Password : " + new String(proxyConfig.getPassword()));
      }

      System.out.println();
   }
}
