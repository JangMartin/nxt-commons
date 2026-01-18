// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RouteMethodAnnotation.java

package com.nextedy.polarion.commons.servlet;

import java.lang.annotation.Annotation;

public interface RouteMethodAnnotation
    extends Annotation
{
    public static interface Delete
        extends Annotation
    {

        public abstract String value();
    }

    public static interface Get
        extends Annotation
    {

        public abstract String value();
    }

    public static interface Options
        extends Annotation
    {

        public abstract String value();
    }

    public static interface Post
        extends Annotation
    {

        public abstract String value();
    }

    public static interface Put
        extends Annotation
    {

        public abstract String value();
    }

}
