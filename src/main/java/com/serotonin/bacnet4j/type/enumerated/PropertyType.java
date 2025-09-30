package com.serotonin.bacnet4j.type.enumerated;

import com.serotonin.bacnet4j.exception.BACnetErrorException;
import com.serotonin.bacnet4j.type.primitive.Enumerated;
import com.serotonin.bacnet4j.util.sero.ByteQueue;

import java.math.BigInteger;

public class PropertyType extends Enumerated{



    public PropertyType(int value) {
        super(value);
    }

    public PropertyType(BigInteger value) {
        super(value);
    }

    public PropertyType(ByteQueue queue) throws BACnetErrorException {
        super(queue);
    }
}
