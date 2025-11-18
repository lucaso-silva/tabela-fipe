package org.lucas.tabelafipe.services;

import java.util.List;

public interface IDataConverter {
    <T> T getData(String json, Class<T> tClass);
    <T> List<T> getDataList(String json, Class<T> tClass);
}
