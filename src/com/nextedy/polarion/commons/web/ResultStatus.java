// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultStatus.java

package com.nextedy.polarion.commons.web;


final class ResultStatus extends Enum
{

    private ResultStatus(String s, int i)
    {
        super(s, i);
    }

    public static ResultStatus[] values()
    {
        ResultStatus aresultstatus[];
        int i;
        ResultStatus aresultstatus1[];
        System.arraycopy(aresultstatus = ENUM$VALUES, 0, aresultstatus1 = new ResultStatus[i = aresultstatus.length], 0, i);
        return aresultstatus1;
    }

    public static ResultStatus valueOf(String s)
    {
        return (ResultStatus)Enum.valueOf(com/nextedy/polarion/commons/web/ResultStatus, s);
    }

    public static final ResultStatus OK;
    public static final ResultStatus ERROR;
    private static final ResultStatus ENUM$VALUES[];

    static 
    {
        OK = new ResultStatus("OK", 0);
        ERROR = new ResultStatus("ERROR", 1);
        ENUM$VALUES = (new ResultStatus[] {
            OK, ERROR
        });
    }
}
