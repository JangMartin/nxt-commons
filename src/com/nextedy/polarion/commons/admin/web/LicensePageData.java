// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAdminServlet.java

package com.nextedy.polarion.commons.admin.web;


// Referenced classes of package com.nextedy.polarion.commons.admin.web:
//            LicenseWrap

class LicensePageData
{

    LicensePageData(LicenseWrap lastValid, LicenseWrap lic, boolean templateInstalled, String version)
    {
        lastValidLicense = lastValid;
        curLic = lic;
        this.version = version;
        this.templateInstalled = templateInstalled;
    }

    public LicenseWrap lastValidLicense;
    public LicenseWrap curLic;
    public String version;
    public boolean templateInstalled;
}
