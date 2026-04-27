package com.myCompany.device_service.service;

import com.myCompany.device_service.entity.Device;
import com.myCompany.device_service.repository.DeviceRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
public class DeviceService {
    private final DeviceRepository deviceRepository;

    public Device addDevice(Device device) {
        return deviceRepository.save(device);
    }

    public Device updateDevice(Integer id,Device device) {
        Device existingDevice = deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id:" + id));
        existingDevice.setName(device.getName());
        existingDevice.setDescription(device.getDescription());
        existingDevice.setModel(device.getModel());

        return deviceRepository.save(existingDevice);
    }

    public Device getDeviceById(Integer id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id: " + id));
    }

    public String deleteDeviceById(Integer id) {
        deviceRepository.deleteById(id);
        return "Device deleted successfully with id: " + id;
    }

    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }
}

