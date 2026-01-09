package com.udacity.catpoint.data;

import java.util.HashSet;
import java.util.Set;

/**
 * Fake repository implementation for integration tests.
 * Stores state information in memory without any persistence.
 */
public class FakeSecurityRepository implements SecurityRepository {

    private Set<Sensor> sensors = new HashSet<>();
    private AlarmStatus alarmStatus = AlarmStatus.NO_ALARM;
    private ArmingStatus armingStatus = ArmingStatus.DISARMED;
    private boolean catDetected = false;

    @Override
    public void addSensor(Sensor sensor) {
        sensors.add(sensor);
    }

    @Override
    public void removeSensor(Sensor sensor) {
        sensors.remove(sensor);
    }

    @Override
    public void updateSensor(Sensor sensor) {
        sensors.remove(sensor);
        sensors.add(sensor);
    }

    @Override
    public void setAlarmStatus(AlarmStatus alarmStatus) {
        this.alarmStatus = alarmStatus;
    }

    @Override
    public void setArmingStatus(ArmingStatus armingStatus) {
        this.armingStatus = armingStatus;
    }

    @Override
    public Set<Sensor> getSensors() {
        return new HashSet<>(sensors);
    }

    @Override
    public AlarmStatus getAlarmStatus() {
        return alarmStatus;
    }

    @Override
    public ArmingStatus getArmingStatus() {
        return armingStatus;
    }

    @Override
    public boolean getCatDetected() {
        return catDetected;
    }

    @Override
    public void setCatDetected(boolean catDetected) {
        this.catDetected = catDetected;
    }
}
