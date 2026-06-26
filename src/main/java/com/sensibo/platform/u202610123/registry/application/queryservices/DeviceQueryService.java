package com.sensibo.platform.u202610123.registry.application.queryservices;

import com.sensibo.platform.u202610123.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u202610123.registry.domain.model.queries.GetDeviceById;

import java.util.Optional;

public interface DeviceQueryService {

    Optional<Device> handle(GetDeviceById query);

}
