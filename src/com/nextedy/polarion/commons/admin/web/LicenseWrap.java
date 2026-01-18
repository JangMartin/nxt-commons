// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAdminServlet.java

package com.nextedy.polarion.commons.admin.web;

import com.nextedy.license.License;

class LicenseWrap
{

    LicenseWrap(License lic, String status, String message)
    {
        this.lic = lic;
        this.status = status;
        this.message = message;
    }

    public License lic;
    public String status;
    public String message;
}
