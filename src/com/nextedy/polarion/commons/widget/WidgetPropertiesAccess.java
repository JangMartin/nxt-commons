// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WidgetPropertiesAccess.java

package com.nextedy.polarion.commons.widget;

import com.nextedy.polarion.commons.model.IDropdownOption;
import com.polarion.alm.shared.api.model.eo.*;
import com.polarion.alm.shared.api.model.rp.parameter.*;
import com.polarion.alm.shared.api.model.rp.widget.RichPageWidgetRenderingContext;
import com.polarion.alm.shared.api.utils.collections.ImmutableStrictList;
import com.polarion.alm.shared.api.utils.collections.StrictList;
import java.util.*;
import java.util.function.Consumer;

public class WidgetPropertiesAccess
{
    private static class CustomEnumDropdownOption
        implements IDropdownOption
    {

        public String getId()
        {
            return id;
        }

        public String getIcon()
        {
            return icon;
        }

        public String getLabel()
        {
            return label;
        }

        public boolean equalsToString(String v)
        {
            return id.equals(v);
        }

        private String id;
        private String label;
        private String icon;

        public CustomEnumDropdownOption(String id, String label)
        {
            icon = "/polarion/icons/default/enums/type_generic.gif";
            this.id = id;
            this.label = label;
        }

        public CustomEnumDropdownOption(EnumOption e)
        {
            icon = "/polarion/icons/default/enums/type_generic.gif";
            id = e.id();
            label = e.label();
            icon = (String)e.fields().iconURL().get();
        }
    }


    public WidgetPropertiesAccess(RichPageWidgetRenderingContext context, String panels[])
    {
        this.panels = new LinkedList();
        this.context = context;
        for(int i = 0; i < panels.length; i++)
            addCompositeParameter(panels[i]);

    }

    protected void addCompositeParameter(CompositeParameter compositeParameter)
    {
        if(compositeParameter != null)
            panels.add(compositeParameter);
    }

    protected void addCompositeParameter(String id)
    {
        CompositeParameter compositeParameter = (CompositeParameter)getParameter(id);
        addCompositeParameter(compositeParameter);
    }

    protected Iterator getPanels()
    {
        return panels.iterator();
    }

    public RichPageParameter getParameter(String name)
    {
        RichPageParameter param = null;
        try
        {
            param = context.parameter(name);
        }
        catch(Exception exception) { }
        for(Iterator panels = getPanels(); panels.hasNext();)
            try
            {
                CompositeParameter compositeParameter = (CompositeParameter)panels.next();
                param = compositeParameter.get(name);
            }
            catch(Exception exception1) { }

        return param;
    }

    public Iterator getMultiCompositeIteratorParem(String name)
    {
        return getMultiCompositeIteratorValue((MultiParameter)getParameter(name));
    }

    public static Iterator getMultiCompositeIteratorValue(MultiParameter p)
    {
        if(p != null)
            return p.get().iterator();
        else
            return Collections.emptyIterator();
    }

    public boolean getBooleanParam(String key)
    {
        return getBooleanValue((BooleanParameter)getParameter(key));
    }

    public static boolean getBooleanValue(BooleanParameter p)
    {
        if(p != null)
            return p.value();
        else
            return false;
    }

    public EnumOption getEnumParam(String key)
    {
        return getEnumValue((EnumParameter)getParameter(key));
    }

    public static EnumOption getEnumValue(EnumParameter enumParameter)
    {
        if(enumParameter != null)
            return enumParameter.singleValue();
        else
            return null;
    }

    public List getMultiEnumParam(String key)
    {
        return getMultiEnumValue((EnumParameter)getParameter(key));
    }

    public static List getMultiEnumValue(EnumParameter enumParameter)
    {
        if(enumParameter != null)
            return enumParameter.values().asList();
        else
            return Collections.emptyList();
    }

    public Date getDateParam(String key)
    {
        DateParameter dateParameter = (DateParameter)getParameter(key);
        if(dateParameter != null)
            return dateParameter.value();
        else
            return null;
    }

    public int getIntegerParam(String key)
    {
        return getIntegerValue((IntegerParameter)getParameter(key));
    }

    public static int getIntegerValue(IntegerParameter param)
    {
        if(param != null)
            return param.value().intValue();
        else
            return 0;
    }

    public String getStringParam(String key)
    {
        return getStringValue((StringParameter)getParameter(key));
    }

    public static String getStringValue(StringParameter stringParameter)
    {
        if(stringParameter != null)
            return stringParameter.value();
        else
            return null;
    }

    public String getScriptParameter(String key)
    {
        return getScriptValue((ScriptParameter)getParameter(key));
    }

    public static String getScriptValue(ScriptParameter scriptParameter)
    {
        if(scriptParameter != null)
            return scriptParameter.value();
        else
            return null;
    }

    public String getCustomEnumParam(String key)
    {
        return getCustomEnumValue((CustomEnumParameter)getParameter(key));
    }

    public static String getCustomEnumValue(CustomEnumParameter parameter)
    {
        if(parameter != null)
            return parameter.singleValue();
        else
            return null;
    }

    public static String getCustomEnumName(CustomEnumParameter parameter)
    {
        if(parameter != null)
            return parameter.singleName();
        else
            return null;
    }

    public IDropdownOption getDropdownOptionParam(String key)
    {
        return getDropdownOptionValue(getParameter(key));
    }

    public static IDropdownOption getDropdownOptionValue(RichPageParameter parameter)
    {
        if(parameter instanceof EnumParameter)
        {
            EnumParameter eP = (EnumParameter)parameter;
            if(eP.singleValue() != null)
                return new CustomEnumDropdownOption(eP.singleValue());
        }
        if(parameter instanceof CustomEnumParameter)
        {
            CustomEnumParameter cP = (CustomEnumParameter)parameter;
            if(cP.singleValue() != null)
                return new CustomEnumDropdownOption(cP.singleValue(), cP.singleName());
        }
        return null;
    }

    public List getMultiDropDownParam(String key)
    {
        return getMultiDropDownValue(getParameter(key));
    }

    public static List getMultiDropDownValue(RichPageParameter parameter)
    {
        final List res = new LinkedList();
        if(parameter instanceof EnumParameter)
        {
            EnumParameter eP = (EnumParameter)parameter;
            eP.values().forEach(new Consumer() {

                public void accept(EnumOption t)
                {
                    res.add(new CustomEnumDropdownOption(t));
                }

                public volatile void accept(Object obj)
                {
                    accept((EnumOption)obj);
                }

                private final List val$res;

            
            {
                res = list;
                super();
            }
            }
);
        }
        if(parameter instanceof CustomEnumParameter)
        {
            CustomEnumParameter cP = (CustomEnumParameter)parameter;
            ArrayList values = cP.values().toArrayList();
            ArrayList names = cP.names().toArrayList();
            for(int i = 0; i < names.size(); i++)
                res.add(new CustomEnumDropdownOption((String)values.get(i), (String)names.get(i)));

        }
        return res;
    }

    public static com.polarion.alm.shared.api.model.rp.parameter.CustomEnumParameter.Builder buildCustomEnumnParameter(ParameterFactory factory, String label, List options, IDropdownOption defaultOption)
    {
        com.polarion.alm.shared.api.model.rp.parameter.CustomEnumParameter.Builder builder = factory.customEnum(label);
        IDropdownOption o;
        for(Iterator iterator = options.iterator(); iterator.hasNext(); builder.addEnumItem(o.getId(), o.getLabel()))
            o = (IDropdownOption)iterator.next();

        if(defaultOption != null)
            builder.singleValue(defaultOption.getId());
        return builder;
    }

    protected RichPageWidgetRenderingContext context;
    private List panels;
}
