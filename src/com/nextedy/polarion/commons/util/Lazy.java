// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lazy.java

package com.nextedy.polarion.commons.util;

import java.util.Objects;
import java.util.function.Supplier;

public final class Lazy
    implements Supplier
{

    private Lazy(Supplier supplier, boolean memoize)
    {
        this.supplier = (Supplier)Objects.requireNonNull(supplier, "supplier");
        this.memoize = memoize;
    }

    private Lazy(Object value)
    {
        this.value = value;
    }

    public static Lazy of(Object value)
    {
        return new Lazy(value);
    }

    public static Lazy of(Supplier supplier)
    {
        return new Lazy(supplier, true);
    }

    public static Lazy ofNonmemoized(Supplier supplier)
    {
        return new Lazy(supplier, false);
    }

    public Object get()
    {
        if(supplier == null)
            return value;
        Supplier s = supplier;
        if(!memoize)
            return s.get();
        synchronized(this)
        {
            s = supplier;
            if(s != null)
            {
                value = s.get();
                supplier = null;
            }
        }
        return value;
    }

    public boolean isInitialized()
    {
        return supplier == null;
    }

    private volatile Supplier supplier;
    private volatile boolean memoize;
    private Object value;
}
