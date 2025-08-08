package vmware.samples.common;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import org.apache.commons.configuration.Configuration;
import org.apache.commons.configuration.ConfigurationException;
import org.apache.commons.configuration.ConversionException;
import org.apache.commons.configuration.PropertiesConfiguration;

public class ParametersHelper {
   private Map<Option, Boolean> optionMap = new LinkedHashMap();

   public ParametersHelper(List<Option> optionList) {
      Iterator optionIter = optionList.iterator();

      while(optionIter.hasNext()) {
         Option option = (Option)optionIter.next();
         this.optionMap.put(option, option.isRequired());
      }

   }

   public Map<String, Object> parse(String[] args, String sampleName) throws ParseException, ConfigurationException {
      Map<String, Object> parsedOptions = new HashMap();
      if (args.length == 0) {
         this.printUsage(sampleName);
      }

      List<Option> optionsToParseFromCmdLine = new ArrayList();
      List<Option> optionsToParseFromConfig = new ArrayList();
      Iterator optionIter = this.optionMap.keySet().iterator();

      while(optionIter.hasNext()) {
         Option option = (Option)((Option)optionIter.next()).clone();
         option.setRequired(false);
         optionsToParseFromConfig.add(option);
      }

      CommandLineParser parser = new DefaultParser();
      CommandLine cmd = parser.parse(this.getOptions(optionsToParseFromConfig), args);
      Iterator<Option> optionsIter = optionsToParseFromConfig.iterator();
      Option option;
      Object optionValue;
      if (cmd.hasOption("config-file")) {
         PropertiesConfiguration config = new PropertiesConfiguration(args[1]);

         label43:
         while(true) {
            while(true) {
               if (!optionsIter.hasNext()) {
                  break label43;
               }

               option = (Option)optionsIter.next();
               optionValue = this.getOptionValueFromConfig(option, config);
               if (optionValue != null && !optionValue.toString().isEmpty()) {
                  option.setRequired(false);
                  optionsToParseFromCmdLine.add(option);
                  parsedOptions.put(option.getLongOpt(), optionValue);
               } else {
                  option.setRequired((Boolean)this.optionMap.get(option));
                  optionsToParseFromCmdLine.add(option);
               }
            }
         }
      } else {
         optionsToParseFromCmdLine = new ArrayList(this.optionMap.keySet());
      }

      optionsIter = optionsToParseFromCmdLine.iterator();
      CommandLine cmdOverrideArgs = parser.parse(this.getOptions(optionsToParseFromCmdLine), args);

      while(optionsIter.hasNext()) {
         option = (Option)optionsIter.next();
         optionValue = this.getOptionValueFromCmdLine(option, cmdOverrideArgs);
         if (optionValue != null && !optionValue.toString().isEmpty()) {
            parsedOptions.put(option.getLongOpt(), optionValue);
         }
      }

      return parsedOptions;
   }

   private Options getOptions(List<Option> optionList) {
      Iterator<Option> optionIter = optionList.iterator();
      Options options = new Options();

      while(optionIter.hasNext()) {
         options.addOption((Option)optionIter.next());
      }

      return options;
   }

   private Object getOptionValueFromConfig(Option option, Configuration config) {
      Object optionValue = null;

      try {
         if (option.getType().equals(Boolean.class)) {
            optionValue = config.getString(option.getLongOpt());
            if (optionValue != null) {
               optionValue = config.getBoolean(option.getLongOpt());
            }
         } else {
            optionValue = config.getString(option.getLongOpt());
         }
      } catch (ConversionException var5) {
         optionValue = null;
      }

      return optionValue;
   }

   private Object getOptionValueFromCmdLine(Option option, CommandLine cmd) {
      Object optionValue = null;
      if (!option.hasArg()) {
         if (cmd.hasOption(option.getLongOpt())) {
            optionValue = true;
         }
      } else {
         optionValue = cmd.getOptionValue(option.getLongOpt());
      }

      return optionValue;
   }

   public void printUsage(String sampleName) {
      HelpFormatter formatter = new HelpFormatter();
      formatter.setOptionComparator(new Comparator<Option>() {
         public int compare(Option option1, Option option2) {
            return 0;
         }
      });
      formatter.printHelp(150, "\njava -cp target/vsphere-samples-6.5.0.jar " + sampleName, "\nSample Options:", this.getOptions(new ArrayList(this.optionMap.keySet())), "", true);
      System.exit(0);
   }
}
