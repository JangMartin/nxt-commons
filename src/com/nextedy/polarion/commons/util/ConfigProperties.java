// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigProperties.java

package com.nextedy.polarion.commons.util;

import com.polarion.alm.tracker.ITrackerService;
import com.polarion.alm.tracker.model.ITrackerProject;
import com.polarion.core.util.logging.Logger;
import com.polarion.platform.core.IPlatform;
import com.polarion.platform.core.PlatformContext;
import com.polarion.platform.repository.config.IConfig;
import com.polarion.platform.repository.config.IRepositoryConfigService;
import com.polarion.subterra.base.data.identification.ContextId;
import com.polarion.subterra.base.data.identification.IContextId;
import java.io.IOException;
import java.io.StringReader;
import java.util.Properties;
import java.util.WeakHashMap;

// Referenced classes of package com.nextedy.polarion.commons.util:
//            LogFactory, TransactionalCache

public class ConfigProperties
{

    private ConfigProperties(IContextId contextId)
    {
        this.contextId = contextId;
        cacheKey = contextId.toNormalizedString();
    }

    public static Properties forProject(String project)
    {
        return (new ConfigProperties(getContextId(project))).getProperties();
    }

    public static Properties forGlobalContext()
    {
        return (new ConfigProperties(ContextId.getGlobalContextId())).getProperties();
    }

    public static Properties forContextId(IContextId contextId)
    {
        return (new ConfigProperties(contextId)).getProperties();
    }

    private static IContextId getContextId(String projectId)
    {
        if(projectId == null)
            return ContextId.getGlobalContextId();
        IContextId contextId = (IContextId)contextIdCache.getValue(projectId);
        if(contextId == null)
        {
            contextId = trackerService.getTrackerProject(projectId).getContextId();
            contextIdCache.setValue(projectId, contextId);
        }
        return contextId;
    }

    private IConfig getContextConfig()
    {
        return repositoryConfigService.getReadConfiguration("com.polarion.context.properties", contextId);
    }

    private String getCacheKey(String project)
    {
        if(project == null)
            return " GLOBAL ";
        else
            return project;
    }

    public Properties getProperties()
    {
        Properties properties = (Properties)txPropertiesCache.getValue(cacheKey);
        if(properties == null)
        {
            properties = loadPropertiesFromPolarionAndRevisionCache();
            txPropertiesCache.setValue(cacheKey, properties);
        }
        return properties;
    }

    private Properties loadPropertiesFromPolarionAndRevisionCache()
    {
        WeakHashMap weakhashmap = revisionBasedPropertiesCache;
        JVM INSTR monitorenter ;
        IConfig config;
        config = getContextConfig();
        if(config == null || config.getData() == null)
            return EMPTYPROPS;
        Properties properties;
        checkPropertieCaches(config, cacheKey);
        properties = (Properties)revisionBasedPropertiesCache.get(cacheKey);
        if(properties == null)
        {
            long revision = -1L;
            properties = new Properties();
            try
            {
                String data = config.getData().toString();
                revision = config.getRevision();
                properties.load(new StringReader(data));
            }
            catch(IOException e)
            {
                log.error(e.getLocalizedMessage(), e);
            }
            properties.put("__revision__", Long.valueOf(revision));
            revisionBasedPropertiesCache.put(cacheKey, properties);
        }
        properties;
        weakhashmap;
        JVM INSTR monitorexit ;
        return;
        weakhashmap;
        JVM INSTR monitorexit ;
        throw ;
    }

    private void checkPropertieCaches(IConfig config, String cacheKey)
    {
label0:
        {
            Properties props;
            Long oldRevision;
            synchronized(revisionBasedPropertiesCache)
            {
                props = (Properties)revisionBasedPropertiesCache.get(cacheKey);
                if(props != null)
                    break label0;
            }
            return;
        }
        if(config != null)
        {
            oldRevision = (Long)props.get("__revision__");
            if(oldRevision == null || oldRevision.longValue() != config.getRevision())
                revisionBasedPropertiesCache.remove(cacheKey);
        }
        weakhashmap;
        JVM INSTR monitorexit ;
    }

    private static final Logger log = LogFactory.getLogger(com/nextedy/polarion/commons/util/ConfigProperties);
    private static final ITrackerService trackerService = (ITrackerService)PlatformContext.getPlatform().lookupService(com/polarion/alm/tracker/ITrackerService);
    private static final IRepositoryConfigService repositoryConfigService = (IRepositoryConfigService)PlatformContext.getPlatform().lookupService(com/polarion/platform/repository/config/IRepositoryConfigService);
    private static TransactionalCache txPropertiesCache = new TransactionalCache();
    private static TransactionalCache contextIdCache = new TransactionalCache();
    private static final WeakHashMap revisionBasedPropertiesCache = new WeakHashMap();
    private static final Properties EMPTYPROPS = new Properties();
    private static final String REVISION_KEY = "__revision__";
    private IContextId contextId;
    private String cacheKey;

}
