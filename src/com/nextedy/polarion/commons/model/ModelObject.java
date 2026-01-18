// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelObject.java

package com.nextedy.polarion.commons.model;

import java.util.HashMap;
import java.util.Map;

// Referenced classes of package com.nextedy.polarion.commons.model:
//            ObjectID

public class ModelObject
{

    public ModelObject(ObjectID objectId)
    {
        fields = new HashMap();
        setObjectId(objectId);
    }

    public ObjectID getObjectId()
    {
        return objectId;
    }

    public void setObjectId(ObjectID objectId)
    {
        this.objectId = objectId;
        id = objectId.getClientId();
        url = objectId.getUrl();
    }

    public String getId()
    {
        return id;
    }

    public String getUrl()
    {
        return url;
    }

    public int hashCode()
    {
        return objectId.hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof ModelObject)
            return objectId.equals(((ModelObject)o).objectId);
        else
            return false;
    }

    public Map getFields()
    {
        return fields;
    }

    public int getSort()
    {
        return sort;
    }

    public void setSort(int sort)
    {
        this.sort = sort;
    }

    private ObjectID objectId;
    private String id;
    private String url;
    private int sort;
    private Map fields;
}
