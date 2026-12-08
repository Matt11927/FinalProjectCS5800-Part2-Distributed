package domain;

public class MissionUpdateEvent {

    private String missionName;

    public MissionUpdateEvent(String missionName) {
        this.missionName = missionName;
    }

    public String getMissionName() {
        return missionName;
    }
}