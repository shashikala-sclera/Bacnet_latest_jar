package com.serotonin.bacnet4j.discover;
import com.serotonin.bacnet4j.discover.DTO.ObjectIdentifierDTO;
import com.serotonin.bacnet4j.type.primitive.UnsignedInteger;

public interface CovListener {
	
    void covNotificationReceived(UnsignedInteger Id, String monitoredObjectidentifier, String value);
}
