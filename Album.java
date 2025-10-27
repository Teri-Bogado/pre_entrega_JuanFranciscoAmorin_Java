package preentregaJFA;

import java.util.ArrayList;

public class Album extends Media{

    private String albumTitle;
    private String band;
    private String recordLabel;
    private int tracks;

    public Album(String name, ArrayList<Double> userScore, ArrayList<Double> criticScore, Categoria cat, String albumTitle, String band, String recordLabel, int tracks) {
        super(name, userScore, criticScore, cat);
        this.albumTitle = albumTitle;
        this.band = band;
        this.recordLabel = recordLabel;
        this.tracks = tracks;

    }

    public void setAlbumTitle(String albumTitle) {
        this.albumTitle = albumTitle;
    }

    public void setBand(String band) {
        this.band = band;
    }

    public void setrecordLabel(String recordLabel) {
        this.recordLabel = recordLabel;
    }

    public String getAlbumTitle() {
        return albumTitle;
    }

    public String getBand() {
        return band;
    }
    
    public String getRecordLabel() {
        return recordLabel;
    }

    public void setTracks(int tracks) {
        this.tracks = tracks;
    }

    public int getTracks() {
        return tracks;
    }
}
