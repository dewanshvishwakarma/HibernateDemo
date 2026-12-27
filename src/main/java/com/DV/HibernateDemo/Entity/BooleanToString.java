package com.DV.HibernateDemo.Entity;

import jakarta.persistence.AttributeConverter;

public class BooleanToString implements AttributeConverter<Boolean,String> {
    @Override
    public String convertToDatabaseColumn(Boolean attribute) {
        if (attribute==null){
            return null;
        }

        if(attribute==true){
            return "Yes";
        }
        return "No";
    }

    @Override
    public Boolean convertToEntityAttribute(String dbData) {
        if(dbData.equals("Yes")){
            return true;
        }
        return false;
    }
}
