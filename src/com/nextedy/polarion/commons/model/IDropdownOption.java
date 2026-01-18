// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IDropdownOption.java

package com.nextedy.polarion.commons.model;


public interface IDropdownOption
{

    public abstract String getId();

    public abstract String getLabel();

    public abstract String getIcon();

    public abstract boolean equalsToString(String s);
}
