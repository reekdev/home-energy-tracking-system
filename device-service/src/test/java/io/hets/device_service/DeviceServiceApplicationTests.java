package io.hets.device_service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import io.hets.device_service.entity.Device;
import io.hets.device_service.model.DeviceType;
import io.hets.device_service.repository.DeviceRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
class DeviceServiceApplicationTests {

	private final DeviceRepository deviceRepository;

	@Autowired
	public DeviceServiceApplicationTests(DeviceRepository deviceRepository) {
		this.deviceRepository = deviceRepository;
	}

	@Test
	void contextLoads() {
	}

	@Disabled
	@Test
	void createDevices() {
		for (int i = 1; i <= 200; ++i) {
			var device = Device.builder()
					.name("Device" + i)
					.deviceType(DeviceType.values()[i % DeviceType.values().length])
					.location("Location" + (i % 5))
					.userId((long) ((i % 10) + 1))
					.build();
			deviceRepository.save(device);
		}

		log.info("Device repository has been populated.");
	}
}
