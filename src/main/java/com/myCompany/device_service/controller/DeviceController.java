package com.myCompany.device_service.controller;

import com.myCompany.device_service.entity.Device;
import com.myCompany.device_service.service.DeviceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/devices")
//convert to resful convention http://p.ip.fi/5M2H
@RequiredArgsConstructor
public class DeviceController {
    private final DeviceService deviceService;

    Logger logger = LoggerFactory.getLogger(DeviceController.class);

    @PostMapping
    public ResponseEntity<Device> addDevice(@RequestBody Device device)
    {
        return ResponseEntity.ok(deviceService.addDevice(device));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getDeviceById(@PathVariable Integer id){
        Device device = deviceService.getDeviceById(id);
        return ResponseEntity.ok(device);
    }
    @GetMapping
    public ResponseEntity<List<Device>> getAllDevices(){
//       List<Device> devices = deviceService.getAllDevices();
        return ResponseEntity.ok(deviceService.getAllDevices());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Device> updateDevice(
            @PathVariable Integer id,
            @RequestBody Device device
    ) {
        device.setId(id);
        Device updatedDevice = deviceService.updateDevice(id, device);
        return ResponseEntity.ok(updatedDevice);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDevice(@PathVariable Integer id){
        String message = deviceService.deleteDeviceById(id);
        return ResponseEntity.ok(message);
    }

}

