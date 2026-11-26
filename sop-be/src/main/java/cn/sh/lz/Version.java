package cn.sh.lz;

import ch.qos.logback.classic.LoggerContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.apache.catalina.util.ServerInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.hibernate.validator.HibernateValidator;
import org.postgresql.Driver;
import org.springdoc.core.SpringDocConfigProperties;
import org.springframework.boot.SpringBootVersion;
import org.springframework.core.SpringVersion;
import org.yaml.snakeyaml.Yaml;

import javax.net.ssl.SSLContext;
import java.net.URL;
import java.util.Arrays;
import java.util.Properties;
import java.util.jar.Manifest;

public class Version {
    public static void main(String[] args) throws Exception {
        System.out.println("JVM TLS: " + Arrays.toString(SSLContext.getDefault().getDefaultSSLParameters().getProtocols()));
        Properties p = new Properties();
        System.out.println("Spring Boot: " + SpringBootVersion.getVersion());
        System.out.println("Commons Lang3: " + StringUtils.class.getPackage().getImplementationVersion());
        System.out.println("Jackson Bom: " + ObjectMapper.class.getPackage().getImplementationVersion());
        System.out.println("Java: " + System.getProperty("java.version"));
        System.out.println("Hibernate Validator: " + HibernateValidator.class.getPackage().getImplementationVersion());
        System.out.println("Log4j2: " + LogManager.class.getPackage().getImplementationVersion());
        p.load(LoggerContext.class.getResourceAsStream("/META-INF/maven/ch.qos.logback/logback-classic/pom.properties"));
        System.out.println("Logback: " + p.getProperty("version"));
        URL u = new URL("jar:" + Data.class.getProtectionDomain().getCodeSource().getLocation() + "!/META-INF/MANIFEST.MF");
        System.out.println("Lombok: " + new Manifest(u.openStream()).getMainAttributes().getValue("Lombok-Version"));
        System.out.println("Postgresql: " + Driver.class.getPackage().getImplementationVersion());
        p.load(Yaml.class.getResourceAsStream("/META-INF/maven/org.yaml/snakeyaml/pom.properties"));
        System.out.println("Snakeyaml: " + p.getProperty("version"));
        System.out.println("Spring Framework: " + SpringVersion.getVersion());
        System.out.println("Springdoc: " + SpringDocConfigProperties.class.getPackage().getImplementationVersion());
        System.out.println("Tomcat: " + ServerInfo.getServerNumber());
        p.load(Yaml.class.getResourceAsStream("/META-INF/maven/com.github.f4b6a3/uuid-creator/pom.properties"));
        System.out.println("Uuid Creator: " + p.getProperty("version"));
    }
}
