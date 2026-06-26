package com.sensibo.platform.u202610123.registry.application.commandservices;

import com.sensibo.platform.u202610123.registry.domain.model.commands.CreateDeviceCommand;
import com.sensibo.platform.u202610123.shared.application.result.ApplicationError;
import com.sensibo.platform.u202610123.shared.application.result.Result;

public interface DeviceCommandService {

    Result<Long, ApplicationError> handle(CreateDeviceCommand command);

}
