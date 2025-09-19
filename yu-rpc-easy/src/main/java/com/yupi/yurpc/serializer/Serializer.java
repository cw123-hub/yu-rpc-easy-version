package com.yupi.yurpc.serializer;


import java.io.IOException;

/**
 * @author cw
 * @description
 * @create 2025-09-15 17:22
 **/
public interface Serializer {
    <T> byte[] serialize(T t) throws IOException;

    <T> T deserialize( byte[] bytes,Class<T> type) throws IOException;
}
