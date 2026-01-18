// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IRestHandler.java

package com.nextedy.polarion.commons.model;

import java.util.Map;

// Referenced classes of package com.nextedy.polarion.commons.model:
//            Data, ModelObject

public interface IRestHandler
{

    public abstract Data getData(Map map);

    public abstract ModelObject updateItem(String s, Map map);

    public abstract ModelObject createItem(String s, Map map);

    public abstract ModelObject deleteItem(String s, Map map);
}
