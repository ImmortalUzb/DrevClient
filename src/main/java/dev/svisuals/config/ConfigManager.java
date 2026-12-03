package dev.svisuals.config;
import dev.svisuals.module.ClientModule;
import dev.svisuals.module.ModuleManager;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;
public final class ConfigManager {
    private Path file(){return Path.of("config","svisuals","modules.properties");}
    public void load(ModuleManager manager){
        Path p=file(); if(!Files.exists(p))return; Properties props=new Properties();
        try(InputStream in=Files.newInputStream(p)){props.load(in);for(ClientModule m:manager.all())m.setEnabled(Boolean.parseBoolean(props.getProperty(m.name(),"false")));}
        catch(IOException ignored){}
    }
    public void save(ModuleManager manager){
        Path p=file(); try{Files.createDirectories(p.getParent());Properties props=new Properties();for(ClientModule m:manager.all())props.setProperty(m.name(),Boolean.toString(m.enabled()));try(OutputStream out=Files.newOutputStream(p)){props.store(out,"SVisuals module configuration");}}
        catch(IOException ignored){}
    }
}
