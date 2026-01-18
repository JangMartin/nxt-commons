// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IProduct.java

package com.nextedy.polarion.commons;

import com.nextedy.license.License;

public interface IProduct
{

    public abstract License getLicense();

    public abstract void revalidateLicense();

    public abstract String getVersion();

    public abstract String getRawVersion();

    public abstract String getPluginId();

    public abstract String getReleaseDate();
}
