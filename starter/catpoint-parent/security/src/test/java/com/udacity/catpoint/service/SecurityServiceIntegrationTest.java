package com.udacity.catpoint.service;

import com.udacity.catpoint.data.*;
import com.udacity.catpoint.image.ImageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SecurityServiceIntegrationTest {

    private SecurityService securityService;
    private SecurityRepository securityRepository;

    @Mock
    private ImageService imageService;

    @BeforeEach
    void init() {
        securityRepository = new FakeSecurityRepository();
        securityService = new SecurityService(securityRepository, imageService);
    }

    @Test
    void integration_sensorActivated_systemArmed_setsPendingAlarm() {
        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);
        Sensor sensor = new Sensor("Door", SensorType.DOOR);
        securityService.addSensor(sensor);
        securityService.changeSensorActivationStatus(sensor, true);
        assertEquals(AlarmStatus.PENDING_ALARM, securityRepository.getAlarmStatus());
    }

    @Test
    void integration_catDetected_systemArmedHome_setsAlarm() {
        when(imageService.imageContainsCat(any(), anyFloat())).thenReturn(true);
        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);
        securityService.processImage(new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB));
        assertEquals(AlarmStatus.ALARM, securityRepository.getAlarmStatus());
    }

    @Test
    void integration_systemDisarmed_setsNoAlarm() {
        securityRepository.setAlarmStatus(AlarmStatus.ALARM);
        securityService.setArmingStatus(ArmingStatus.DISARMED);
        assertEquals(AlarmStatus.NO_ALARM, securityRepository.getAlarmStatus());
    }
}
