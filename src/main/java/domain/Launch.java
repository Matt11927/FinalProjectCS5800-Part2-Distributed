package domain;

public class Launch {

    private String id;
    private String missionName;
    private String launchDate;
    private String status;

    public Launch() {
    }

    public Launch(String id,
                  String missionName,
                  String launchDate,
                  String status) {
        this.id = id;
        this.missionName = missionName;
        this.launchDate = launchDate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getMissionName() {
        return missionName;
    }

    public String getLaunchDate() {
        return launchDate;
    }

    public String getStatus() {
        return status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMissionName(String missionName) {
        this.missionName = missionName;
    }

    public void setLaunchDate(String launchDate) {
        this.launchDate = launchDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}