package domain;

public class Launch {

    private String launchId;
    private String missionName;
    private String launchDate;
    private String launchStatus;

    public Launch() {}

    public Launch( String launchId, String missionName, String launchDate, String launchStatus ) {
        this.launchId = launchId;
        this.missionName = missionName;
        this.launchDate = launchDate;
        this.launchStatus = launchStatus;
    }

    public void setLaunchId( String launchId ) { this.launchId = launchId; }

    public void setMissionName( String missionName ) { this.missionName = missionName; }

    public void setLaunchDate( String launchDate ) { this.launchDate = launchDate; }

    public void setLaunchStatus( String launchStatus ) { this.launchStatus = launchStatus; }


    public String getLaunchId() { return launchId; }

    public String getMissionName() { return missionName; }

    public String getLaunchDate() { return launchDate; }

    public String getLaunchStatus() { return launchStatus; }


}