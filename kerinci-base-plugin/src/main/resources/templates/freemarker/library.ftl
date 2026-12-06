<#macro formart_params_layout params><#list params as param>${param.type.memoryLayout}<#if param_has_next>, </#if></#list></#macro>
<#macro formart_params_javatype params><#list params as param>${param.type.javaType} ${param.name}<#if param_has_next>, </#if></#list></#macro>
<#macro formart_params_native params><#list params as param>${native_param(param)}<#if param_has_next>, </#if></#list></#macro>
// GENERATED CLASS, DO NOT MODIFY THIS CLASS: CHANGES WILL BE OVERWRITTEN
package ${packageName};

import ch.szclsb.kerinci.base.api.BitMask;
import ch.szclsb.kerinci.base.api.ForeignString;
import ch.szclsb.kerinci.base.api.Runtime;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;
import java.lang.invoke.MethodHandle;
import java.util.stream.Stream;

import static java.lang.foreign.ValueLayout.ADDRESS;
import static java.lang.foreign.ValueLayout.JAVA_BOOLEAN;
import static java.lang.foreign.ValueLayout.JAVA_INT;
import static java.lang.foreign.ValueLayout.JAVA_LONG;
import static java.lang.foreign.ValueLayout.JAVA_FLOAT;
import static java.lang.foreign.ValueLayout.JAVA_DOUBLE;

public class ${className} {
    private final Runtime runtime;
    private final Arena memorySession;
<#list definition.functions as function>
    private final MethodHandle ${function.handleName};
</#list>

    public ${className}(Runtime runtime, Arena memorySession) {
        this.runtime = runtime;
        this.memorySession = memorySession;
<#list definition.functions as function>
        this.${function.handleName} = runtime.linkMethod("${function.nativeMethod}", <#if function.returnType.javaType != "void">FunctionDescriptor.of(${function.returnType.memoryLayout}<#if function.methodParams?has_content>,</#if><#else>FunctionDescriptor.ofVoid(</#if><@formart_params_layout function.methodParams/>));
</#list>
    }
<#list definition.functions as function>

    /**
    * invokes native method ${function.nativeMethod}
    */
    public ${function.returnType.javaType} ${function.methodName}(<@formart_params_javatype function.methodParams/>) {
        try {
            <#if function.returnType.javaType != "void">var result = </#if>${function.handleName}.invoke(<@formart_params_native function.methodParams/>);
            <#if function.returnType.javaType != "void">return ${native_return(function.returnType, "result")};</#if>
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }
</#list>
}