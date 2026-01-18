// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RequestException.java

package com.nextedy.polarion.commons.servlet;


// Referenced classes of package com.nextedy.polarion.commons.servlet:
//            HttpContext

public class RequestException extends Exception
{

    public RequestException(HttpContext.Status status)
    {
        this.status = status;
    }

    public HttpContext.Status getStatus()
    {
        return status;
    }

    private static final long serialVersionUID = 0xc0c2cf9cf8a267bbL;
    private final HttpContext.Status status;
}
