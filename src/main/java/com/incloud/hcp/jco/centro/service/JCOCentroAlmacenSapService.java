package com.incloud.hcp.jco.centro.service;

import com.incloud.hcp.domain.CentroAlmacenIprovider;

import java.util.List;

public interface JCOCentroAlmacenSapService {
    void extraerCentroAlmacenIpr() throws Exception;

    List<CentroAlmacenIprovider> getCentroAlmacenByCentro(String centro);
    List<CentroAlmacenIprovider> getAllCentroAlmacen();
}
