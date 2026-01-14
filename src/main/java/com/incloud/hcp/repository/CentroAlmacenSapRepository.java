package com.incloud.hcp.repository;

import com.incloud.hcp.domain.CentroAlmacenIprovider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CentroAlmacenSapRepository extends JpaRepository<CentroAlmacenIprovider, Integer> {

    @Query("SELECT c FROM CentroAlmacenIprovider c WHERE c.centro = ?1")
    List<CentroAlmacenIprovider> getCentroAlmacenBlzByCentro(String centro);

    @Query("SELECT c FROM CentroAlmacenIprovider c WHERE c.centro = ?1 and c.codigoAlmacen = ?2")
    List<CentroAlmacenIprovider> getCentroAlmacenBlzByCentroAndCodigoAlmacen(String centro, String codigoAlmacen);

    @Query("SELECT c FROM CentroAlmacenIprovider c")
    List<CentroAlmacenIprovider> getAllCentroAlmacen();

    @Modifying
    @Query("DELETE FROM CentroAlmacenIprovider")
    void deleteAlll();
}
