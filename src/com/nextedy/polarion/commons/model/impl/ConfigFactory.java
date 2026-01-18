// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigFactory.java

package com.nextedy.polarion.commons.model.impl;

import com.google.gson.*;
import java.lang.reflect.Modifier;

// Referenced classes of package com.nextedy.polarion.commons.model.impl:
//            AbstractRestHandler, AbstractConfig

public class ConfigFactory
{
    public static class DefaultConfigExclusionStrategy
        implements ExclusionStrategy
    {

        public boolean shouldSkipClass(Class clazz)
        {
            return false;
        }

        public boolean shouldSkipField(FieldAttributes f)
        {
            return f.getName().equals("product");
        }

        public DefaultConfigExclusionStrategy()
        {
        }
    }


    public void setExclusionStrategy(ExclusionStrategy exclusionStrategy)
    {
        this.exclusionStrategy = exclusionStrategy;
    }

    public ExclusionStrategy getExclusionStrategy()
    {
        return exclusionStrategy;
    }

    public ConfigFactory(Class configClazz)
    {
        this.configClazz = configClazz;
    }

    protected Gson getConfigURLGson()
    {
        if(configURLJsonBuilder == null)
        {
            GsonBuilder builder = (new GsonBuilder()).excludeFieldsWithModifiers(new int[] {
                8, 128, 64
            });
            ExclusionStrategy exclusionStrategy = getExclusionStrategy();
            if(exclusionStrategy != null)
                builder = builder.setExclusionStrategies(new ExclusionStrategy[] {
                    exclusionStrategy
                });
            configURLJsonBuilder = builder.setDateFormat("yyyy-MM-dd HH:mm").create();
        }
        return configURLJsonBuilder;
    }

    public String getConfigJson(AbstractConfig config)
    {
        String dataUrlCfg = getConfigURLGson().toJson(config);
        return dataUrlCfg;
    }

    public AbstractConfig parseDataConfig(String input)
    {
        return (AbstractConfig)getConfigURLGson().fromJson(input, configClazz);
    }

    private ExclusionStrategy exclusionStrategy;
    private Class configClazz;
    private Gson configURLJsonBuilder;
}
