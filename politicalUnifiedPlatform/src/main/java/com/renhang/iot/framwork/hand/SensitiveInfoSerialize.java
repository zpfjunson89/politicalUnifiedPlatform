package com.renhang.iot.framwork.hand;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.renhang.iot.common.util.DesensitizationUtils;
import com.renhang.iot.framwork.annotation.Sensitive;
import com.renhang.iot.project.entity.enums.SensitiveType;

import java.io.IOException;
import java.util.Objects;

/**
 * 脱敏序列化器
 */
public class SensitiveInfoSerialize extends JsonSerializer<String> implements ContextualSerializer {

    private SensitiveType type;
    private int prefixNoMaskLen;
    private int suffixNoMaskLen;
    private String maskStr;

    @Override
    public void serialize(String value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        switch (type) {
            case PHONE:
                gen.writeString(DesensitizationUtils.phone(value));
                break;
            case ID_CARD:
                gen.writeString(DesensitizationUtils.idCard(value));
                break;
            case BANK_CARD:
                gen.writeString(DesensitizationUtils.bankCard(value));
                break;
            case NAME:
                gen.writeString(DesensitizationUtils.name(value));
                break;
            case PLATENUMBER:
                gen.writeString(DesensitizationUtils.plateNumber(value));
                break;
            case COMPANYNAME:
                gen.writeString(DesensitizationUtils.companyName(value));
                break;
                
            case ADDRESS:
                gen.writeString(DesensitizationUtils.address(value));
                break;
            case CUSTOM:
                gen.writeString(DesensitizationUtils.custom(value, prefixNoMaskLen, suffixNoMaskLen, maskStr));
                break;
            default:
                gen.writeString(DesensitizationUtils.custom(value, 1, 1, "*"));
        }
    }

    @Override
    public JsonSerializer<?> createContextual(SerializerProvider prov, BeanProperty property) throws JsonMappingException {
        if (property != null) {
            Sensitive sensitive = property.getAnnotation(Sensitive.class);
            if (sensitive == null) {
                sensitive = property.getContextAnnotation(Sensitive.class);
            }
            if (sensitive != null) {
                SensitiveInfoSerialize serializer = new SensitiveInfoSerialize();
                serializer.type = sensitive.value();
                serializer.prefixNoMaskLen = sensitive.prefixNoMaskLen();
                serializer.suffixNoMaskLen = sensitive.suffixNoMaskLen();
                serializer.maskStr = sensitive.maskStr();
                return serializer;
            }
            return prov.findValueSerializer(property.getType(), property);
        }
        return prov.findNullValueSerializer(null);
    }

    @Override
    public boolean isEmpty(SerializerProvider prov, String value) {
        return Objects.isNull(value) || value.isEmpty();
    }
}