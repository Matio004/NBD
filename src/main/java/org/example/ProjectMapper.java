package org.example;

import com.datastax.oss.driver.api.mapper.annotations.DaoFactory;
import com.datastax.oss.driver.api.mapper.annotations.Mapper;
import org.example.dao.ClientDao;
import org.example.dao.ServiceDao;
import org.example.dao.ServiceRequestDao;

@Mapper
public interface ProjectMapper {
    @DaoFactory
    ClientDao getClientDao();

    @DaoFactory
    ServiceDao getServiceDao();

    @DaoFactory
    ServiceRequestDao getServiceRequestDao();
}
