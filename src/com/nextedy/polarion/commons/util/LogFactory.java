// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogFactory.java

package com.nextedy.polarion.commons.util;

import com.polarion.core.util.logging.Logger;

public class LogFactory
{

    public LogFactory()
    {
    }

    public static Logger getLogger(Class clazz)
    {
        Logger l;
        try
        {
            l = Logger.getLogger(clazz);
        }
        catch(NoSuchMethodError e)
        {
            l = Logger.getLogger(clazz);
        }
        return l;
    }
}
