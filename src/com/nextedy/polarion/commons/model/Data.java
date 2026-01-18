// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Data.java

package com.nextedy.polarion.commons.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.*;

public class Data
{

    public Data()
    {
        items = new LinkedList();
        errors = new ArrayList();
    }

    public String toJSON()
    {
        Gson gson = (new GsonBuilder()).setDateFormat("yyyy-MM-dd").create();
        return gson.toJson(this);
    }

    public static final String DATEFORMAT = "yyyy-MM-dd";
    public Collection items;
    public List errors;
    public String dataURL;
}
