// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Result.java

package com.nextedy.polarion.commons.web;


// Referenced classes of package com.nextedy.polarion.commons.web:
//            ResultStatus

public class Result
{

    public Result()
    {
    }

    public static Result error(String message)
    {
        return create(ResultStatus.ERROR, message);
    }

    public static Result ok(String message)
    {
        return create(ResultStatus.OK, message);
    }

    private static Result create(ResultStatus status, String message)
    {
        Result r = new Result();
        r.status = status;
        r.message = message;
        return r;
    }

    public ResultStatus status;
    public String message;
}
