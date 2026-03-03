package com.cydeo.utils;
import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

public class ConfigurationReader {

private static Properties properties=new Properties();

  static {

      try {

          FileInputStream fileInputStream=new FileInputStream("configuration.properties");
          properties.load(fileInputStream);
      } catch (IOException e) {

          System.out.println("There is a problem with the configuration file path");
      }


  }


    public static String get(String key){
      return  properties.getProperty(key);
    }






}
