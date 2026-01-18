// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAdminServlet.java

package com.nextedy.polarion.commons.admin.web;

import com.nextedy.license.License;

class ValidatorMessage
{

    ValidatorMessage(boolean validationStatus, String message, String status)
    {
        this.message = message != null ? format(message) : message;
        ok = validationStatus;
        this.status = status;
    }

    public static ValidatorMessage fail(String message)
    {
        return new ValidatorMessage(false, message, "INVALID");
    }

    private static String format(String message)
    {
        return message.replaceAll("\\.(?!\\s*<br\\s*/?>)(?!\\s*$)", ".<br>");
    }

    public String message;
    public String status;
    public boolean ok;
}
